package com.example.JobTracker.dto;

public class DashboardStats {
    private long totalJobs;
    private long totalApplications;
    private long appliedCount;
    private long shortlistedCount;
    private long interviewCount;
    private long offerCount;
    private long rejectedCount;

    public DashboardStats() {}

    public DashboardStats(long totalApplications, long appliedCount, long shortlistedCount, 
                         long interviewCount, long offerCount, long rejectedCount) {
        this.totalApplications = totalApplications;
        this.appliedCount = appliedCount;
        this.shortlistedCount = shortlistedCount;
        this.interviewCount = interviewCount;
        this.offerCount = offerCount;
        this.rejectedCount = rejectedCount;
    }

    public DashboardStats(long totalJobs, long totalApplications, long appliedCount, 
                         long shortlistedCount, long interviewCount, long offerCount, long rejectedCount) {
        this.totalJobs = totalJobs;
        this.totalApplications = totalApplications;
        this.appliedCount = appliedCount;
        this.shortlistedCount = shortlistedCount;
        this.interviewCount = interviewCount;
        this.offerCount = offerCount;
        this.rejectedCount = rejectedCount;
    }

    // Getters and setters
    public long getTotalJobs() { return totalJobs; }
    public void setTotalJobs(long totalJobs) { this.totalJobs = totalJobs; }

    public long getTotalApplications() { return totalApplications; }
    public void setTotalApplications(long totalApplications) { this.totalApplications = totalApplications; }

    public long getAppliedCount() { return appliedCount; }
    public void setAppliedCount(long appliedCount) { this.appliedCount = appliedCount; }

    public long getShortlistedCount() { return shortlistedCount; }
    public void setShortlistedCount(long shortlistedCount) { this.shortlistedCount = shortlistedCount; }

    public long getInterviewCount() { return interviewCount; }
    public void setInterviewCount(long interviewCount) { this.interviewCount = interviewCount; }

    public long getOfferCount() { return offerCount; }
    public void setOfferCount(long offerCount) { this.offerCount = offerCount; }

    public long getRejectedCount() { return rejectedCount; }
    public void setRejectedCount(long rejectedCount) { this.rejectedCount = rejectedCount; }
}