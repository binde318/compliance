package com.compliance.compliance_service_desk.controller;

import com.compliance.compliance_service_desk.dto.ApiResponse;
import com.compliance.compliance_service_desk.dto.ComplianceOfficerRequest;
import com.compliance.compliance_service_desk.dto.ComplianceOfficerResponse;
import com.compliance.compliance_service_desk.service.ComplianceOfficerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/officers")
public class ComplianceOfficerController {
    private final ComplianceOfficerService service;
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Void>> createOfficer(
            @RequestBody @Valid ComplianceOfficerRequest request) {
        service.createOfficer(request);
        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .success(true)
                .message("Compliance officer created successfully")
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<ComplianceOfficerResponse>> updateOfficer(
            @PathVariable Long id,
            @RequestBody @Valid ComplianceOfficerRequest request) {
        ComplianceOfficerResponse update = service.updateOfficer(id, request);
        ApiResponse<ComplianceOfficerResponse> response = ApiResponse.<ComplianceOfficerResponse>builder()
                .success(true)
                .message("Officer updated successfully")
                .data(update)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/officers")
    public ResponseEntity<ApiResponse<List<ComplianceOfficerResponse>>> getAllOfficers() {
        List<ComplianceOfficerResponse> officers = service.getAllOfficers();
        ApiResponse<List<ComplianceOfficerResponse>> response = ApiResponse.<List<ComplianceOfficerResponse>>builder()
                .success(true)
                .message("All compliance officers retrieved successfully")
                .data(officers)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponse<ComplianceOfficerResponse>> getOfficerById(
                @PathVariable Long id) {
            return service.getOfficerById(id)
                    .map(officer -> ResponseEntity.ok(
                            ApiResponse.<ComplianceOfficerResponse>builder()
                                    .success(true)
                                    .message("Officer found")
                                    .data(officer)
                                    .timestamp(LocalDateTime.now())
                                    .build()
                    ))
                    .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(ApiResponse.<ComplianceOfficerResponse>builder()
                                    .success(false)
                                    .message("Officer with ID not found")
                                    .data(null)
                                    .timestamp(LocalDateTime.now())
                                    .build()
                            ));
        }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> removeOfficer(@PathVariable Long id) {
        boolean removed = service.removeOfficer(id);

        if (removed) {
            return ResponseEntity.ok(
                    ApiResponse.<Void>builder()
                            .success(true)
                            .message("Officer with ID removed successfully")
                            .data(null)
                            .timestamp(LocalDateTime.now())
                            .build()
            );
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.<Void>builder()
                            .success(false)
                            .message("Officer with ID not found")
                            .data(null)
                            .timestamp(LocalDateTime.now())
                            .build()
                    );
        }
    }


}
