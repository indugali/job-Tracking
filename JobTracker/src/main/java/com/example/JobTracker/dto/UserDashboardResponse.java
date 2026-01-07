package com.example.JobTracker.dto;

import java.util.List;

public class UserDashboardResponse {
    private int total;
    private int interview;
    private int offer;
    private int rejected;
    private List<RecentJob> recentJobs;

    public UserDashboardResponse() {}

    public UserDashboardResponse(int total, int interview, int offer, int rejected, List<RecentJob> recentJobs) {
        this.total = total;
        this.interview = interview;
        this.offer = offer;
        this.rejected = rejected;
        this.recentJobs = recentJobs;
    }

    // Getters and setters
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public int getInterview() { return interview; }
    public void setInterview(int interview) { this.interview = interview; }

    public int getOffer() { return offer; }
    public void setOffer(int offer) { this.offer = offer; }

    public int getRejected() { return rejected; }
    public void setRejected(int rejected) { this.rejected = rejected; }

    public List<RecentJob> getRecentJobs() { return recentJobs; }
    public void setRecentJobs(List<RecentJob> recentJobs) { this.recentJobs = recentJobs; }

    public static class RecentJob {
        private String company;
        private String role;
        private String date;
        private String status;

        public RecentJob() {}

        public RecentJob(String company, String role, String date, String status) {
            this.company = company;
            this.role = role;
            this.date = date;
            this.status = status;
        }

        // Getters and setters
        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }

        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }

        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}