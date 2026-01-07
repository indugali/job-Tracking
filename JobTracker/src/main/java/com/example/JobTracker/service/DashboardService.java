package com.example.JobTracker.service;

import com.example.JobTracker.dto.AdminDashboardResponse;
import com.example.JobTracker.dto.UserDashboardResponse;
import com.example.JobTracker.entity.ApplicationStatus;
import com.example.JobTracker.entity.JobApplication;
import com.example.JobTracker.entity.Job;
import com.example.JobTracker.entity.User;
import com.example.JobTracker.repository.JobApplicationRepository;
import com.example.JobTracker.repository.JobRepository;
import com.example.JobTracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    public UserDashboardResponse getUserDashboard(Long userId) {
        List<JobApplication> userApplications = jobApplicationRepository.findByUserIdOrderByApplicationDateDesc(userId);
        
        int total = userApplications.size();
        int interview = (int) userApplications.stream().filter(app -> app.getApplicationStatus() == ApplicationStatus.INTERVIEW).count();
        int offer = (int) userApplications.stream().filter(app -> app.getApplicationStatus() == ApplicationStatus.OFFERED).count();
        int rejected = (int) userApplications.stream().filter(app -> app.getApplicationStatus() == ApplicationStatus.REJECTED).count();

        List<UserDashboardResponse.RecentJob> recentJobs = userApplications.stream()
                .limit(5)
                .map(app -> new UserDashboardResponse.RecentJob(
                        app.getJob().getCompany(),
                        app.getJob().getTitle(),
                        app.getApplicationDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                        app.getApplicationStatus().toString()
                ))
                .collect(Collectors.toList());

        return new UserDashboardResponse(total, interview, offer, rejected, recentJobs);
    }

    public UserDashboardResponse getUserDashboardByEmail(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return getUserDashboard(user.getId());
    }

    public AdminDashboardResponse getAdminDashboard() {
        List<Job> allJobs = jobRepository.findAll();
        List<JobApplication> allApplications = jobApplicationRepository.findAll();

        int jobsPosted = allJobs.size();
        int applications = allApplications.size();
        int shortlisted = (int) allApplications.stream().filter(app -> app.getApplicationStatus() == ApplicationStatus.INTERVIEW).count();
        int offers = (int) allApplications.stream().filter(app -> app.getApplicationStatus() == ApplicationStatus.OFFERED).count();

        List<AdminDashboardResponse.JobSummary> jobList = allJobs.stream()
                .map(job -> {
                    long applicantCount = jobApplicationRepository.countByJobId(job.getId());
                    return new AdminDashboardResponse.JobSummary(
                            job.getTitle(),
                            (int) applicantCount,
                            job.getPostedDate() != null ? job.getPostedDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) : "N/A",
                            job.isActive() ? "ACTIVE" : "CLOSED"
                    );
                })
                .collect(Collectors.toList());

        return new AdminDashboardResponse(jobsPosted, applications, shortlisted, offers, jobList);
    }
}