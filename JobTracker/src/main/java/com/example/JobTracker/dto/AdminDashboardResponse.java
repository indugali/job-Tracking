package com.example.JobTracker.dto;

import java.util.List;

public class AdminDashboardResponse {
    private int jobsPosted;
    private int applications;
    private int shortlisted;
    private int offers;
    private List<JobSummary> jobList;

    public AdminDashboardResponse() {}

    public AdminDashboardResponse(int jobsPosted, int applications, int shortlisted, int offers, List<JobSummary> jobList) {
        this.jobsPosted = jobsPosted;
        this.applications = applications;
        this.shortlisted = shortlisted;
        this.offers = offers;
        this.jobList = jobList;
    }

    // Getters and setters
    public int getJobsPosted() { return jobsPosted; }
    public void setJobsPosted(int jobsPosted) { this.jobsPosted = jobsPosted; }

    public int getApplications() { return applications; }
    public void setApplications(int applications) { this.applications = applications; }

    public int getShortlisted() { return shortlisted; }
    public void setShortlisted(int shortlisted) { this.shortlisted = shortlisted; }

    public int getOffers() { return offers; }
    public void setOffers(int offers) { this.offers = offers; }

    public List<JobSummary> getJobList() { return jobList; }
    public void setJobList(List<JobSummary> jobList) { this.jobList = jobList; }

    public static class JobSummary {
        private String title;
        private int applicants;
        private String postedDate;
        private String status;

        public JobSummary() {}

        public JobSummary(String title, int applicants, String postedDate, String status) {
            this.title = title;
            this.applicants = applicants;
            this.postedDate = postedDate;
            this.status = status;
        }

        // Getters and setters
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public int getApplicants() { return applicants; }
        public void setApplicants(int applicants) { this.applicants = applicants; }

        public String getPostedDate() { return postedDate; }
        public void setPostedDate(String postedDate) { this.postedDate = postedDate; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}