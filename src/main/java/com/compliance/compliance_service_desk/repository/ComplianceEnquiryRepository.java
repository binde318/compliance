package com.compliance.compliance_service_desk.repository;


import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.compliance.compliance_service_desk.model.ComplianceEnquiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ComplianceEnquiryRepository extends JpaRepository<ComplianceEnquiry,Long> {
    List<ComplianceEnquiry> findByStatus(EnquiryStatus status);
    List<ComplianceEnquiry> findByStatusNotAndCreatedAtBefore(EnquiryStatus status, LocalDateTime dateTime);
   // List<ComplianceEnquiry> findByStatusAndCreatedAtBefore(EnquiryStatus status, LocalDateTime cutoff);

}
