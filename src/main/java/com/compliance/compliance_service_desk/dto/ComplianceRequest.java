package com.compliance.compliance_service_desk.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceRequest {
    private String staffName;
    private String staffEmail;
    private String department;
    private String enquiryDescription;
    private Long assignedOfficerId;
    private String enquiryCategory;

}
