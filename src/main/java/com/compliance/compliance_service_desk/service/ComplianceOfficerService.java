package com.compliance.compliance_service_desk.service;


import com.compliance.compliance_service_desk.dto.ComplianceOfficerRequest;
import com.compliance.compliance_service_desk.dto.ComplianceOfficerResponse;

import java.util.List;
import java.util.Optional;

public interface ComplianceOfficerService {
    void createOfficer(ComplianceOfficerRequest request);
    List<ComplianceOfficerResponse> getAllOfficers();
    ComplianceOfficerResponse updateOfficer(Long id, ComplianceOfficerRequest request);
    boolean removeOfficer(Long id);
    Optional<ComplianceOfficerResponse> getOfficerById(Long id);

}
