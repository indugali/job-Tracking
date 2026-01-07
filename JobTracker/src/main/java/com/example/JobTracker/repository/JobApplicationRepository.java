package com.example.JobTracker.repository;

import com.example.JobTracker.entity.JobApplication;
import com.example.JobTracker.entity.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    
    Optional<JobApplication> findByJobIdAndUserId(Long jobId, Long userId);
    
    List<JobApplication> findByUserIdOrderByApplicationDateDesc(Long userId);
    
    List<JobApplication> findAllByOrderByApplicationDateDesc();
    
    long countByUserId(Long userId);
    
    long countByJobId(Long jobId);
    
    long countByUserIdAndApplicationStatus(Long userId, ApplicationStatus status);
    
    long countByApplicationStatus(ApplicationStatus status);
    
    boolean existsByJobIdAndUserId(Long jobId, Long userId);
    
    @Query("SELECT ja FROM JobApplication ja JOIN FETCH ja.job JOIN FETCH ja.user ORDER BY ja.applicationDate DESC")
    List<JobApplication> findAllWithJobAndUser();
}