package com.compliance.compliance_service_desk.service.impl;

import com.compliance.compliance_service_desk.dto.ComplianceRequest;
import com.compliance.compliance_service_desk.dto.ComplianceResponse;
import com.compliance.compliance_service_desk.dto.EmailDetails;
import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.compliance.compliance_service_desk.exception.ResourceNotFoundException;
import com.compliance.compliance_service_desk.mapper.ComplianceEnquiryMapper;
import com.compliance.compliance_service_desk.model.ComplianceEnquiry;
import com.compliance.compliance_service_desk.model.ComplianceOfficer;
import com.compliance.compliance_service_desk.repository.ComplianceEnquiryRepository;
import com.compliance.compliance_service_desk.repository.ComplianceOfficerRepository;
import com.compliance.compliance_service_desk.service.AuditService;
import com.compliance.compliance_service_desk.service.ComplianceEnquiryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ComplianceEnquiryServiceImplementation implements ComplianceEnquiryService {
    @Value("${spring.admin.email}")
    private String adminEmail;
    @Value("${app.notification.reassign-subject}")
    private String reassignSubject;
    @Value("${app.notification.reassign-body}")
    private String reassignBody;
    @Value("${app.notification.new-enquiry-subject}")
    private String newEnquirySubject;
    @Value("${app.notification.new-enquiry-body}")
    private String newEnquiryBody;
    private final ComplianceEnquiryRepository enquiryRepository;
    private final ComplianceOfficerRepository officerRepository;
    private final EmailService emailService;
    private final AuditService auditService;


    @Override
    @Transactional
    public void createEnquiry(ComplianceRequest request) {
        ComplianceOfficer officer = officerRepository.findById(request.getAssignedOfficerId())
                .orElseThrow(() -> new RuntimeException(
                        "Assigned officer with ID " + request.getAssignedOfficerId() + " not found"));

        ComplianceEnquiry enquiry = ComplianceEnquiryMapper.mapToEntity(request, officer);
        enquiry.setStatus(EnquiryStatus.NEW);
        enquiryRepository.save(enquiry);

        auditService.logAction(request.getStaffName(),
                "Created enquiry (" + enquiry.getId() + ") assigned to officer: " + officer.getComplianceOfficerName());

        String body = newEnquiryBody
                .replace("{officerName}", officer.getComplianceOfficerName());

        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient(new String[] {
                officer.getEmail(),
                adminEmail
        });
        emailDetails.setSubject(newEnquirySubject);
        emailDetails.setMessageBody(body);
        emailService.sendEmail(emailDetails);
    }

    @Override
    @Transactional
    public ComplianceResponse updateStatus(Long id, EnquiryStatus newStatus) {
        ComplianceEnquiry enquiry = enquiryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enquiry not found"));
        if (!isValidTransition(enquiry.getStatus(), newStatus)) {
            throw new RuntimeException("Invalid status transition: "
                    + enquiry.getStatus() + " -> " + newStatus);
        }

        enquiry.setStatus(newStatus);
        ComplianceEnquiry updated = enquiryRepository.save(enquiry);
        auditService.logAction("SYSTEM", "Updated enquiry (" + id + ") status from " + enquiry.getStatus() + " to " + newStatus);

        return ComplianceEnquiryMapper.mapToResponse(updated);
    }

    @Override
    @Transactional
    public ComplianceResponse updateCompliance(Long id, EnquiryStatus status, ComplianceRequest request) {
        ComplianceEnquiry enquiry = enquiryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found with id: " + id));
        if (status != null) {
            EnquiryStatus currentStatus = enquiry.getStatus();

            if (!isValidTransition(currentStatus, status)) {
                throw new RuntimeException(
                        "Invalid status transition: " + currentStatus + " -> " + status
                );
            }
            enquiry.setStatus(status);
        }
        updateEnquiryFields(enquiry, request);

        ComplianceEnquiry updated = enquiryRepository.save(enquiry);
        auditService.logAction(request.getStaffName() != null ? request.getStaffName() : "SYSTEM",
                "Updated enquiry (" + id + ") details and status to " + enquiry.getStatus());
        return ComplianceEnquiryMapper.mapToResponse(updated);
    }

    private void updateEnquiryFields(ComplianceEnquiry enquiry, ComplianceRequest request) {
        if (request.getStaffName() != null) {
            enquiry.setStaffName(request.getStaffName());
        }
        if (request.getDepartment() != null) {
            enquiry.setDepartment(request.getDepartment());
        }
        if (request.getEnquiryDescription() != null) {
            enquiry.setEnquiryDescription(request.getEnquiryDescription());
        }
        if (request.getEnquiryCategory() != null) {
            enquiry.setEnquiryCategory(request.getEnquiryCategory());
        }
    }

    @Override
    public List<ComplianceEnquiry> findByStatus(EnquiryStatus status) {
        return enquiryRepository.findByStatus(status);
    }

    @Override
    public Optional<ComplianceResponse> getComplianceById(Long id) {
        return enquiryRepository.findById(id)
                .map(ComplianceEnquiryMapper::mapToResponse);
    }

    @Override
    public List<ComplianceResponse> getAllComplianceEnquiry() {
        return enquiryRepository.findAll()
                .stream()
                .map(ComplianceEnquiryMapper::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ComplianceResponse reassignEnquiry(Long enquiryId, Long assignedOfficerId) {
        ComplianceEnquiry enquiry = enquiryRepository.findById(enquiryId)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found"));

        ComplianceOfficer newOfficer = officerRepository.findById(assignedOfficerId)
                .orElseThrow(() -> new ResourceNotFoundException("Officer not found"));

        enquiry.setComplianceOfficer(newOfficer);
        enquiry.setStatus(EnquiryStatus.RE_ASSIGNED);
        enquiryRepository.save(enquiry);
        String body = reassignBody
                .replace("{officerName}", newOfficer.getComplianceOfficerName())
                .replace("{enquiryId}", enquiry.getId().toString())
                .replace("{category}", enquiry.getEnquiryCategory())
                .replace("{description}", enquiry.getEnquiryDescription());
        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient(new String[] {
                newOfficer.getEmail(),
                adminEmail
        });
        emailDetails.setSubject(reassignSubject);
        emailDetails.setMessageBody(body
        );

        emailService.sendEmail(emailDetails);
        auditService.logAction("SYSTEM",
                "Reassigned enquiry (" + enquiry.getId() + ") to officer: " + newOfficer.getComplianceOfficerName());

        return ComplianceEnquiryMapper.mapToResponse(enquiry);
    }
    private boolean isValidTransition(EnquiryStatus current, EnquiryStatus next) {
        if (current == EnquiryStatus.RESOLVED) {
            return false;
        }
        return true;
    }
}
