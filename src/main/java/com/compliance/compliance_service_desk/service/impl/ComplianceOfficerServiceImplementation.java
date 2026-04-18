package com.compliance.compliance_service_desk.service.impl;

import com.compliance.compliance_service_desk.dto.ComplianceOfficerRequest;
import com.compliance.compliance_service_desk.dto.ComplianceOfficerResponse;
import com.compliance.compliance_service_desk.mapper.ComplianceOfficerMapper;
import com.compliance.compliance_service_desk.model.ComplianceOfficer;
import com.compliance.compliance_service_desk.repository.ComplianceOfficerRepository;
import com.compliance.compliance_service_desk.service.ComplianceOfficerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ComplianceOfficerServiceImplementation implements ComplianceOfficerService {
    private final ComplianceOfficerRepository repository;
    @Transactional
    @Override
    public void createOfficer(ComplianceOfficerRequest request) {
        ComplianceOfficer officer = ComplianceOfficerMapper.mapToComplianceOfficerEntity(request);
        repository.save(officer);
    }

    @Override
    public List<ComplianceOfficerResponse> getAllOfficers() {
        return repository.findAll()
                .stream()
                .map(ComplianceOfficerMapper::mapToComplianceOfficerResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ComplianceOfficerResponse updateOfficer(Long id, ComplianceOfficerRequest request) {
        ComplianceOfficer officer = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Officer not found with ID: "));

        officer.setEmail(request.getEmail());
        officer.setRole(request.getRole());

        ComplianceOfficer updated = repository.save(officer);
        return (ComplianceOfficerMapper.mapToComplianceOfficerResponse(updated));
//
    }
    @Override
    public Optional<ComplianceOfficerResponse> getOfficerById(Long id) {
        return repository.findById(id)
                .map(ComplianceOfficerMapper::mapToComplianceOfficerResponse);
    }



    @Override
    public boolean removeOfficer(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
