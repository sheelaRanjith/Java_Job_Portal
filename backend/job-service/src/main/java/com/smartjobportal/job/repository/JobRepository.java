package com.smartjobportal.job.repository;

import com.smartjobportal.job.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    Page<Job> findByApprovedTrue(Pageable pageable);
    Page<Job> findByApprovedTrueAndLocationContainingIgnoreCaseAndSkillsContainingIgnoreCase(String location, String skill, Pageable pageable);
}
