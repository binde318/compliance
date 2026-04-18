package com.compliance.compliance_service_desk.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailDetails {
    private String[] recipient;
    private String messageBody;
    private String subject;
}
