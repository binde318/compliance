package com.compliance.compliance_service_desk.dto;

import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceResponse {
    private Long id;
    private String staffName;
    private String staffEmail;
    private String department;
    private String enquiryDescription;
    private String enquiryCategory;
    private EnquiryStatus status;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "Africa/Lagos")
    private LocalDateTime createdAt;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "Africa/Lagos")
    private LocalDateTime updatedAt;
    private ComplianceOfficerResponse complianceOfficer;
}
