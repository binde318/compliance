package com.compliance.compliance_service_desk.service.impl;

import com.compliance.compliance_service_desk.dto.EmailDetails;
import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.compliance.compliance_service_desk.model.ComplianceEnquiry;
import com.compliance.compliance_service_desk.model.ComplianceOfficer;
import com.compliance.compliance_service_desk.repository.ComplianceEnquiryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SlaSchedulerService {
    private final ComplianceEnquiryRepository repository;
    private final EmailService emailService;
    @Value("${spring.admin.email}")
    private String adminEmail;
    @Scheduled(cron = "0 * * * * *")
    public void checkOverdueEnquiries() {
        log.info("Scheduler is running at {}", LocalDateTime.now());
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(1);
        // fetch enquiries not resolved and older than 24 hrs
        List<ComplianceEnquiry> overdueEnquiries =
                repository.findByStatusNotAndCreatedAtBefore(EnquiryStatus.RESOLVED, threshold);
        log.info("Found {} overdue enquiries.", overdueEnquiries.size());
        for (ComplianceEnquiry enquiry : overdueEnquiries) {
            ComplianceOfficer officer = enquiry.getComplianceOfficer();

            String body = "Reminder: Enquiry " + enquiry.getId() +
                    " (" + enquiry.getEnquiryCategory() + ") has not been resolved within 24 hours.\n" +
                    "Assigned Officer: " + officer.getComplianceOfficerName();

            EmailDetails emailDetails = new EmailDetails();
            emailDetails.setRecipient(new String[]{
                    officer.getEmail(),    // notify officer
                    adminEmail    // notify admin too
            });
            emailDetails.setSubject("Unresolved Enquiry Alert, please do well to resolve it fast");
            emailDetails.setMessageBody(body);

            emailService.sendEmail(emailDetails);
            log.info("Sent overdue notification for enquiry {}", enquiry.getId());
        }
    }
}
