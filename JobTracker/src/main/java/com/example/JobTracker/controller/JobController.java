package com.example.JobTracker.controller;

import com.example.JobTracker.dto.*;
import com.example.JobTracker.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {
    
    @Autowired
    private JobService jobService;
    
    // Admin: Create Job
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<JobResponse> createJob(@RequestBody JobRequest request, Authentication auth) {
        JobResponse job = jobService.createJob(request, auth.getName());
        return ResponseEntity.ok(job);
    }
    
    // Admin: Update Job
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<JobResponse> updateJob(@PathVariable Long id, @RequestBody JobRequest request, Authentication auth) {
        JobResponse job = jobService.updateJob(id, request, auth.getName());
        return ResponseEntity.ok(job);
    }
    
    // Admin: Delete Job
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id, Authentication auth) {
        jobService.deleteJob(id, auth.getName());
        return ResponseEntity.ok().build();
    }
    
    // Get all active jobs (for users)
    @GetMapping
    public ResponseEntity<List<JobResponse>> getActiveJobs() {
        List<JobResponse> jobs = jobService.getActiveJobs();
        return ResponseEntity.ok(jobs);
    }
    
    // Admin: Get all jobs
    @GetMapping("/admin/all")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<List<JobResponse>> getAllJobs(Authentication auth) {
        System.out.println("=== JobController.getAllJobs() START ===");
        System.out.println("Called by: " + (auth != null ? auth.getName() : "null"));
        System.out.println("User authorities: " + (auth != null ? auth.getAuthorities() : "null"));
        
        List<JobResponse> jobs = jobService.getAllJobs();
        
        System.out.println("Controller returning " + jobs.size() + " jobs");
        System.out.println("=== JobController.getAllJobs() END ===");
        
        return ResponseEntity.ok(jobs);
    }
    
    // Get job by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobResponse> getJobById(@PathVariable Long id) {
        JobResponse job = jobService.getJobById(id);
        return ResponseEntity.ok(job);
    }
    
    // Debug endpoint to check authentication
    @GetMapping("/debug/auth")
    public ResponseEntity<String> debugAuth(Authentication auth) {
        if (auth == null) {
            return ResponseEntity.ok("No authentication");
        }
        return ResponseEntity.ok("User: " + auth.getName() + ", Authorities: " + auth.getAuthorities());
    }
    
    // Simple test endpoint for admin
    @GetMapping("/admin/test")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<String> adminTest(Authentication auth) {
        return ResponseEntity.ok("Admin test successful for: " + auth.getName());
    }
    
    // Debug endpoint to count jobs
    @GetMapping("/admin/count")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<String> countJobs() {
        long count = jobService.countAllJobs();
        System.out.println("Job count requested - Total: " + count);
        return ResponseEntity.ok("Total jobs in database: " + count);
    }
    
    // Simple endpoint to test database connection
    @GetMapping("/admin/db-test")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @CrossOrigin(origins = "*")
    public ResponseEntity<String> testDatabase() {
        try {
            long count = jobService.countAllJobs();
            return ResponseEntity.ok("Database connection OK. Job count: " + count);
        } catch (Exception e) {
            return ResponseEntity.ok("Database error: " + e.getMessage());
        }
    }
}