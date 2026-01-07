package com.example.JobTracker.service;

import com.example.JobTracker.dto.*;
import com.example.JobTracker.entity.*;
import com.example.JobTracker.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobApplicationService {
    
    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    // User: Apply for a job
    public ApplicationResponse applyForJob(Long jobId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        if (user.getRole() != Role.ROLE_USER) {
            throw new RuntimeException("Only users can apply for jobs");
        }
        
        Job job = jobRepository.findById(jobId)
            .orElseThrow(() -> new RuntimeException("Job not found"));
            
        if (job.isActive() != true) {
            throw new RuntimeException("Job is not active");
        }
        
        // Check if user already applied
        if (jobApplicationRepository.existsByJobIdAndUserId(jobId, user.getId())) {
            throw new RuntimeException("You have already applied for this job");
        }
        
        JobApplication application = new JobApplication(job, user);
        JobApplication savedApplication = jobApplicationRepository.save(application);
        
        return mapToApplicationResponse(savedApplication);
    }
    
    // User: Get my applications
    public List<ApplicationResponse> getMyApplications(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        List<JobApplication> applications = jobApplicationRepository.findByUserIdOrderByApplicationDateDesc(user.getId());
        
        return applications.stream()
            .map(this::mapToApplicationResponse)
            .collect(Collectors.toList());
    }
    
    // Admin: Get all applications
    public List<ApplicationResponse> getAllApplications(String adminEmail) {
        User admin = userRepository.findByEmail(adminEmail)
            .orElseThrow(() -> new RuntimeException("Admin not found"));
            
        if (admin.getRole() != Role.ROLE_ADMIN) {
            throw new RuntimeException("Only admins can view all applications");
        }
        
        List<JobApplication> applications = jobApplicationRepository.findAllWithJobAndUser();
        
        return applications.stream()
            .map(this::mapToApplicationResponse)
            .collect(Collectors.toList());
    }
    
    // Admin: Update application status
    public ApplicationResponse updateApplicationStatus(Long applicationId, ApplicationStatus status, String adminEmail) {
        User admin = userRepository.findByEmail(adminEmail)
            .orElseThrow(() -> new RuntimeException("Admin not found"));
            
        if (admin.getRole() != Role.ROLE_ADMIN) {
            throw new RuntimeException("Only admins can update application status");
        }
        
        JobApplication application = jobApplicationRepository.findById(applicationId)
            .orElseThrow(() -> new RuntimeException("Application not found"));
            
        application.setApplicationStatus(status);
        JobApplication updatedApplication = jobApplicationRepository.save(application);
        
        return mapToApplicationResponse(updatedApplication);
    }
    
    // Get user dashboard stats
    public DashboardStats getUserDashboardStats(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        long totalApplications = jobApplicationRepository.countByUserId(user.getId());
        long appliedCount = jobApplicationRepository.countByUserIdAndApplicationStatus(user.getId(), ApplicationStatus.APPLIED);
        long shortlistedCount = jobApplicationRepository.countByUserIdAndApplicationStatus(user.getId(), ApplicationStatus.SHORTLISTED);
        long interviewCount = jobApplicationRepository.countByUserIdAndApplicationStatus(user.getId(), ApplicationStatus.INTERVIEW);
        long offerCount = jobApplicationRepository.countByUserIdAndApplicationStatus(user.getId(), ApplicationStatus.OFFERED);
        long rejectedCount = jobApplicationRepository.countByUserIdAndApplicationStatus(user.getId(), ApplicationStatus.REJECTED);
        
        return new DashboardStats(totalApplications, appliedCount, shortlistedCount, interviewCount, offerCount, rejectedCount);
    }
    
    // Get admin dashboard stats
    public DashboardStats getAdminDashboardStats(String adminEmail) {
        User admin = userRepository.findByEmail(adminEmail)
            .orElseThrow(() -> new RuntimeException("Admin not found"));
            
        if (admin.getRole() != Role.ROLE_ADMIN) {
            throw new RuntimeException("Only admins can view admin dashboard");
        }
        
        long totalJobs = jobRepository.count();
        long totalApplications = jobApplicationRepository.count();
        long appliedCount = jobApplicationRepository.countByApplicationStatus(ApplicationStatus.APPLIED);
        long shortlistedCount = jobApplicationRepository.countByApplicationStatus(ApplicationStatus.SHORTLISTED);
        long interviewCount = jobApplicationRepository.countByApplicationStatus(ApplicationStatus.INTERVIEW);
        long offerCount = jobApplicationRepository.countByApplicationStatus(ApplicationStatus.OFFERED);
        long rejectedCount = jobApplicationRepository.countByApplicationStatus(ApplicationStatus.REJECTED);
        
        return new DashboardStats(totalJobs, totalApplications, appliedCount, shortlistedCount, interviewCount, offerCount, rejectedCount);
    }
    
    private ApplicationResponse mapToApplicationResponse(JobApplication application) {
        return new ApplicationResponse(
            application.getId(),
            application.getJob().getId(),
            application.getJob().getTitle(),
            application.getJob().getCompany(),
            application.getJob().getLocation(),
            application.getJob().getSalary(),
            application.getApplicationDate(),
            application.getApplicationStatus(),
            application.getUser().getFirstName() + " " + application.getUser().getLastName(),
            application.getUser().getEmail()
        );
    }
}