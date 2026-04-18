package com.compliance.compliance_service_desk.repository;


import com.compliance.compliance_service_desk.model.AuditLogs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLogs, Long> {
}
