package com.compliance.compliance_service_desk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ComplianceServiceDeskApplication {
	public static void main(String[] args) {
		SpringApplication.run(ComplianceServiceDeskApplication.class, args);
	}

}
