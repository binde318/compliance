package com.compliance.compliance_service_desk.service.impl;

import com.compliance.compliance_service_desk.model.AuditLogs;
import com.compliance.compliance_service_desk.repository.AuditLogRepository;
import com.compliance.compliance_service_desk.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditServiceImplementation implements AuditService {
    private final AuditLogRepository repository;
    @Override
    public void logAction(String staff, String action) {
        AuditLogs logs = AuditLogs.builder()
                .staff(staff)
                .action(action)
                .build();
        repository.save(logs);
    }
}
