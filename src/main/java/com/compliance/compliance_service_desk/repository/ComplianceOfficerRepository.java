package com.compliance.compliance_service_desk.repository;

import com.compliance.compliance_service_desk.model.ComplianceOfficer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComplianceOfficerRepository extends JpaRepository<ComplianceOfficer,Long> {
    Optional<ComplianceOfficer> findByEmail(String officerEmail);
}
