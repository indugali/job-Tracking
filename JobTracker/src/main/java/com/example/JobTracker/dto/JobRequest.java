package com.example.JobTracker.dto;

import com.example.JobTracker.entity.JobType;

public class JobRequest {
    private String title;
    private String company;
    private String description;
    private String location;
    private Double salary;
    private String experience;
    private JobType jobType;
    private boolean active;
    
    // Getters and setters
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
    
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}