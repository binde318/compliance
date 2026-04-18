package com.compliance.compliance_service_desk.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceOfficerResponse {
    private Long assignedOfficerId;
    private String complianceOfficerName;
    private String email;
    private String role;
}
