package com.compliance.compliance_service_desk.mapper;


import com.compliance.compliance_service_desk.dto.ComplianceOfficerResponse;
import com.compliance.compliance_service_desk.dto.ComplianceRequest;
import com.compliance.compliance_service_desk.dto.ComplianceResponse;
import com.compliance.compliance_service_desk.model.ComplianceEnquiry;
import com.compliance.compliance_service_desk.model.ComplianceOfficer;

public class ComplianceEnquiryMapper {


    public static ComplianceResponse mapToResponse(final ComplianceEnquiry enquiry) {
        ComplianceOfficer officer = enquiry.getComplianceOfficer();

        return ComplianceResponse.builder()
                .id(enquiry.getId())
                .staffName(enquiry.getStaffName())
                .staffEmail(enquiry.getStaffEmail())
                .department(enquiry.getDepartment())
                .enquiryDescription(enquiry.getEnquiryDescription())
                .enquiryCategory(enquiry.getEnquiryCategory())
                .status(enquiry.getStatus())
                .createdAt(enquiry.getCreatedAt())
                .updatedAt(enquiry.getUpdatedAt())
                .complianceOfficer(officer != null ? ComplianceOfficerResponse.builder()
                        .assignedOfficerId(officer.getAssignedOfficerId())
                        .complianceOfficerName(officer.getComplianceOfficerName())
                        .email(officer.getEmail())
                        .role(officer.getRole())
                        .build() : null)
                .build();
    }

    public static ComplianceEnquiry mapToEntity(final ComplianceRequest request, final ComplianceOfficer complianceOfficer){
        return ComplianceEnquiry.builder()
                .staffName(request.getStaffName())
                .staffEmail(request.getStaffEmail())
                .department(request.getDepartment())
                .enquiryDescription(request.getEnquiryDescription())
                .enquiryCategory(request.getEnquiryCategory())
               // .status(request.getStatus())
                .complianceOfficer(complianceOfficer)
                .build();

    }

}
