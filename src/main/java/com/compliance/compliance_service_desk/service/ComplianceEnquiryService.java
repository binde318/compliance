package com.compliance.compliance_service_desk.service;

import com.compliance.compliance_service_desk.dto.ComplianceRequest;
import com.compliance.compliance_service_desk.dto.ComplianceResponse;
import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.compliance.compliance_service_desk.model.ComplianceEnquiry;

import java.util.List;
import java.util.Optional;

public interface ComplianceEnquiryService {

    void createEnquiry(ComplianceRequest request);
    ComplianceResponse updateStatus(Long id, EnquiryStatus newStatus);
    ComplianceResponse updateCompliance(Long id, EnquiryStatus status, ComplianceRequest request);
    List<ComplianceEnquiry> findByStatus(EnquiryStatus status);
    Optional<ComplianceResponse> getComplianceById(Long id);
    List<ComplianceResponse> getAllComplianceEnquiry();
    ComplianceResponse reassignEnquiry(Long enquiryId, Long newOfficerId);
//    boolean removeEnquiry(Long id);
}
