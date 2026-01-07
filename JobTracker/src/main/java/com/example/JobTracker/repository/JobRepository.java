package com.example.JobTracker.repository;

import com.example.JobTracker.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    List<Job> findByActiveOrderByPostedDateDesc(boolean active);
    
    List<Job> findByCreatedByIdOrderByPostedDateDesc(Long createdById);
    
    List<Job> findAllByOrderByPostedDateDesc();
    
    long countByCreatedById(Long createdById);
}