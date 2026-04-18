package com.compliance.compliance_service_desk.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceOfficerRequest {
    private String complianceOfficerName;
    private String email;
    private String role;
}
