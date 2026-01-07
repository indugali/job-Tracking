package com.example.JobTracker.controller;

import com.example.JobTracker.dto.*;
import com.example.JobTracker.entity.ApplicationStatus;
import com.example.JobTracker.service.JobApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class JobApplicationController {
    
    @Autowired
    private JobApplicationService jobApplicationService;
    
    // User: Apply for a job
    @PostMapping("/apply/{jobId}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<ApplicationResponse> applyForJob(@PathVariable Long jobId, Authentication auth) {
        ApplicationResponse application = jobApplicationService.applyForJob(jobId, auth.getName());
        return ResponseEntity.ok(application);
    }
    
    // User: Get my applications
    @GetMapping("/my-applications")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<List<ApplicationResponse>> getMyApplications(Authentication auth) {
        List<ApplicationResponse> applications = jobApplicationService.getMyApplications(auth.getName());
        return ResponseEntity.ok(applications);
    }
    
    // Admin: Get all applications
    @GetMapping("/admin/applications")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<List<ApplicationResponse>> getAllApplications(Authentication auth) {
        List<ApplicationResponse> applications = jobApplicationService.getAllApplications(auth.getName());
        return ResponseEntity.ok(applications);
    }
    
    // Admin: Update application status
    @PutMapping("/admin/applications/{id}/status")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApplicationResponse> updateApplicationStatus(
            @PathVariable Long id, 
            @RequestParam ApplicationStatus status,
            Authentication auth) {
        ApplicationResponse application = jobApplicationService.updateApplicationStatus(id, status, auth.getName());
        return ResponseEntity.ok(application);
    }
}