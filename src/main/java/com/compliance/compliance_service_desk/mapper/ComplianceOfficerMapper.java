package com.compliance.compliance_service_desk.mapper;

import com.compliance.compliance_service_desk.dto.ComplianceOfficerRequest;
import com.compliance.compliance_service_desk.dto.ComplianceOfficerResponse;
import com.compliance.compliance_service_desk.model.ComplianceOfficer;

public class ComplianceOfficerMapper {
    public static ComplianceOfficer mapToComplianceOfficerEntity(ComplianceOfficerRequest request){
        return ComplianceOfficer.builder()
                .complianceOfficerName(request.getComplianceOfficerName())
                .email(request.getEmail())
                .role(request.getRole())
                .build();
    }

    public static ComplianceOfficerResponse mapToComplianceOfficerResponse(ComplianceOfficer complianceOfficer){
        return ComplianceOfficerResponse.builder()
                .assignedOfficerId(complianceOfficer.getAssignedOfficerId())
                .complianceOfficerName(complianceOfficer.getComplianceOfficerName())
                .email(complianceOfficer.getEmail())
                .role(complianceOfficer.getRole())
                .build();
    }
}
