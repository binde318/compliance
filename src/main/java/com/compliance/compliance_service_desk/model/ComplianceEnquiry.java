package com.compliance.compliance_service_desk.model;

import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "COMPLIANCE_ENQUIRY")
public class ComplianceEnquiry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "STAFF_NAME", length = 100)
    private String staffName;
    @Column(name = "STAFF_EMAIL", length = 100)
    private String staffEmail;
    @Column(name = "DEPARTMENT", length = 100)
    private String department;
    @Column(name = "ENQUIRY_DESCRIPTION", length = 100)
    private String enquiryDescription;
    @Column(name = "ENQUIRY_CATEGORY", nullable = false)
    private String enquiryCategory;
    @Enumerated(EnumType.STRING)
    @Column(name = "ENQUIRY_STATUS", length = 50)
    private EnquiryStatus status;
    @Column(name = "REASSIGNED", length = 50)
    private Boolean reassigned;
    @Column(name = "CREATED_AT")
    @CreationTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "Africa/Lagos")
    private LocalDateTime createdAt;
    @Column(name = "UPDATED_AT")
    @UpdateTimestamp
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "Africa/Lagos")
    private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ASSIGNED_OFFICER_ID")
    @JsonIgnore
    private ComplianceOfficer complianceOfficer;
}
