package com.compliance.compliance_service_desk.model;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "COMPLIANCE_OFFICER")
@Entity
public class ComplianceOfficer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignedOfficerId;
    @Column(name = "OFFICER_NAME", length = 100)
    private String complianceOfficerName;
    @Column(name = "OFFICER_EMAIL", length = 100)
    private String email;
    @Column(name = "OFFICER_ROLE", length = 100)
    private String role;
}
