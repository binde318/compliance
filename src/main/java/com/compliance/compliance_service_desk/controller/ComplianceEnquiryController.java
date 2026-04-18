package com.compliance.compliance_service_desk.controller;

import com.compliance.compliance_service_desk.dto.ApiResponse;
import com.compliance.compliance_service_desk.dto.ComplianceRequest;
import com.compliance.compliance_service_desk.dto.ComplianceResponse;
import com.compliance.compliance_service_desk.enums.EnquiryStatus;
import com.compliance.compliance_service_desk.exception.ResourceNotFoundException;
import com.compliance.compliance_service_desk.model.ComplianceEnquiry;
import com.compliance.compliance_service_desk.service.ComplianceEnquiryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/compliance")
public class ComplianceEnquiryController {
    private final ComplianceEnquiryService service;
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createEnquiry(
            @RequestBody @Valid ComplianceRequest request) {
        service.createEnquiry(request);
        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .success(true)
                .message("Enquiry created successfully")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<ComplianceResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam EnquiryStatus status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<ComplianceResponse>>> getAllComplianceEnquiries() {
        List<ComplianceResponse> enquiries = service.getAllComplianceEnquiry();

        ApiResponse<List<ComplianceResponse>> response = ApiResponse.<List<ComplianceResponse>>builder()
                .success(true)
                .message("All enquiries retrieved successfully")
                .data(enquiries)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<ComplianceEnquiry>>> getByStatus(
            @PathVariable @Valid EnquiryStatus status) {

        List<ComplianceEnquiry> enquiries = service.findByStatus(status);

        if (enquiries.isEmpty()) {
            ApiResponse<List<ComplianceEnquiry>> noDataResponse = ApiResponse.<List<ComplianceEnquiry>>builder()
                    .success(false)
                    .message("No enquiries found for status: " + status)
                    .data(null)
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(noDataResponse);
        }

        ApiResponse<List<ComplianceEnquiry>> response = ApiResponse.<List<ComplianceEnquiry>>builder()
                .success(true)
                .message("Enquiries retrieved successfully")
                .data(enquiries)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ComplianceResponse>> updateCompliance(
            @PathVariable Long id,
            @RequestParam(required = false) EnquiryStatus status,
            @RequestBody @Valid ComplianceRequest request) {

        ComplianceResponse updatedEnquiry = service.updateCompliance(id, status, request);

        ApiResponse<ComplianceResponse> response = ApiResponse.<ComplianceResponse>builder()
                .success(true)
                .message("Enquiry updated successfully")
                .data(updatedEnquiry)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ComplianceResponse>> getComplianceById(@PathVariable Long id) {
        ComplianceResponse response = service.getComplianceById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found with id: " + id));

        ApiResponse<ComplianceResponse> apiResponse = ApiResponse.<ComplianceResponse>builder()
                .success(true)
                .message("Enquiry retrieved successfully")
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{enquiryId}/reassign/{assignedOfficerId}")
    public ResponseEntity<ApiResponse<ComplianceResponse>> reassignEnquiry(
            @PathVariable Long enquiryId,
            @PathVariable Long assignedOfficerId) {

        ComplianceResponse response = service.reassignEnquiry(enquiryId, assignedOfficerId);

        ApiResponse<ComplianceResponse> apiResponse = ApiResponse.<ComplianceResponse>builder()
                .success(true)
                .message("Enquiry reassigned successfully")
                .data(response)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(apiResponse);
    }

}

