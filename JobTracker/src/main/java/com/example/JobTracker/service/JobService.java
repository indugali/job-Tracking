package com.example.JobTracker.service;

import com.example.JobTracker.dto.*;
import com.example.JobTracker.entity.*;
import com.example.JobTracker.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobService {
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    // Admin: Create Job
    public JobResponse createJob(JobRequest request, String adminEmail) {
        System.out.println("=== JobService.createJob() START ===");
        System.out.println("Admin email: " + adminEmail);
        System.out.println("Job title: " + request.getTitle());
        System.out.println("Job company: " + request.getCompany());
        System.out.println("Job active: " + request.isActive());
        
        User admin = userRepository.findByEmail(adminEmail)
            .orElseThrow(() -> new RuntimeException("Admin not found: " + adminEmail));
        
        System.out.println("Admin found: " + admin.getFirstName() + " " + admin.getLastName());
        
        Job job = new Job(
            request.getTitle(),
            request.getCompany(),
            request.getDescription(),
            request.getLocation(),
            request.getSalary(),
            request.getExperience(),
            request.getJobType(),
            admin
        );
        
        // Ensure postedDate is set
        if (job.getPostedDate() == null) {
            job.setPostedDate(java.time.LocalDateTime.now());
        }
        
        job.setActive(request.isActive());
        
        System.out.println("Job object created - Active: " + job.isActive() + ", PostedDate: " + job.getPostedDate());
        
        Job savedJob = jobRepository.save(job);
        System.out.println("Job saved with ID: " + savedJob.getId());
        
        // Verify job was saved
        long totalJobs = jobRepository.count();
        System.out.println("Total jobs in database after save: " + totalJobs);
        
        JobResponse response = mapToJobResponse(savedJob, null);
        System.out.println("=== JobService.createJob() END ===");
        
        return response;
    }
    
    // Admin: Update Job
    public JobResponse updateJob(Long jobId, JobRequest request, String adminEmail) {
        User admin = userRepository.findByEmail(adminEmail)
            .orElseThrow(() -> new RuntimeException("Admin not found"));
        
        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));
            
        job.setTitle(request.getTitle());
        job.setCompany(request.getCompany());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());
        job.setExperience(request.getExperience());
        job.setJobType(request.getJobType());
        job.setActive(request.isActive());
        
        Job updatedJob = jobRepository.save(job);
        return mapToJobResponse(updatedJob, null);
    }
    
    // Admin: Delete Job
    public void deleteJob(Long jobId, String adminEmail) {
        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));
        jobRepository.delete(job);
    }
    
    // Get all active jobs (for users)
    public List<JobResponse> getActiveJobs() {
        List<Job> jobs = jobRepository.findByActiveOrderByPostedDateDesc(true);
        return jobs.stream()
            .map(job -> mapToJobResponse(job, null))
            .collect(Collectors.toList());
    }
    
    // Get all jobs (for admin)
    public List<JobResponse> getAllJobs() {
        System.out.println("=== JobService.getAllJobs() START ===");
        
        long totalCount = jobRepository.count();
        System.out.println("Total jobs in database: " + totalCount);
        
        List<Job> jobs = jobRepository.findAllByOrderByPostedDateDesc();
        System.out.println("Jobs retrieved from repository: " + jobs.size());
        
        for (Job job : jobs) {
            System.out.println("Job ID: " + job.getId() + ", Title: " + job.getTitle() + 
                             ", Active: " + job.isActive() + ", PostedDate: " + job.getPostedDate());
        }
        
        List<JobResponse> responses = jobs.stream()
            .map(job -> {
                JobResponse response = mapToJobResponse(job, null);
                System.out.println("Mapped JobResponse - ID: " + response.getId() + ", Title: " + response.getTitle());
                return response;
            })
            .collect(Collectors.toList());
        
        System.out.println("Returning " + responses.size() + " job responses");
        System.out.println("=== JobService.getAllJobs() END ===");
        
        return responses;
    }
    
    // Get job by ID
    public JobResponse getJobById(Long jobId) {
        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));
        return mapToJobResponse(job, null);
    }
    
    // Count all jobs
    public long countAllJobs() {
        return jobRepository.count();
    }
    
    private JobResponse mapToJobResponse(Job job, User user) {
        JobResponse response = new JobResponse(
            job.getId(),
            job.getTitle(),
            job.getCompany(),
            job.getDescription(),
            job.getLocation(),
            job.getSalary(),
            job.getExperience(),
            job.getJobType(),
            job.getPostedDate(),
            job.isActive(),
            job.getCreatedBy() != null ? job.getCreatedBy().getFirstName() + " " + job.getCreatedBy().getLastName() : "Unknown"
        );
        
        if (user != null) {
            boolean hasApplied = jobApplicationRepository.existsByJobIdAndUserId(job.getId(), user.getId());
            response.setHasApplied(hasApplied);
        }
        
        return response;
    }
}