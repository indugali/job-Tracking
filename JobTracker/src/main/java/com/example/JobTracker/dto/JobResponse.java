package com.example.JobTracker.dto;

import com.example.JobTracker.entity.JobType;
import java.time.LocalDateTime;

public class JobResponse {
    private Long id;
    private String title;
    private String company;
    private String description;
    private String location;
    private Double salary;
    private String experience;
    private JobType jobType;
    private LocalDateTime postedDate;
    private boolean active;
    private String createdByName;
    private boolean hasApplied;
    
    public JobResponse() {}
    
    public JobResponse(Long id, String title, String company, String description, String location, 
                      Double salary, String experience, JobType jobType, LocalDateTime postedDate, 
                      boolean active, String createdByName) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.experience = experience;
        this.jobType = jobType;
        this.postedDate = postedDate;
        this.active = active;
        this.createdByName = createdByName;
    }
    
    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
    
    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }
    
    public JobType getJobType() { return jobType; }
    public void setJobType(JobType jobType) { this.jobType = jobType; }
    
    public LocalDateTime getPostedDate() { return postedDate; }
    public void setPostedDate(LocalDateTime postedDate) { this.postedDate = postedDate; }
    
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    
    public String getCreatedByName() { return createdByName; }
    public void setCreatedByName(String createdByName) { this.createdByName = createdByName; }
    
    public boolean isHasApplied() { return hasApplied; }
    public void setHasApplied(boolean hasApplied) { this.hasApplied = hasApplied; }
}