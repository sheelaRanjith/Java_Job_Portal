package com.smartjobportal.job.service;

import com.smartjobportal.job.dto.JobRequest;
import com.smartjobportal.job.entity.Job;
import com.smartjobportal.job.exception.ResourceNotFoundException;
import com.smartjobportal.job.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job create(JobRequest request) {
        Job job = Job.builder()
                .title(request.title())
                .description(request.description())
                .location(request.location())
                .skills(request.skills())
                .employerId(request.employerId())
                .approved(false)
                .createdAt(LocalDateTime.now())
                .build();
        return jobRepository.save(job);
    }

    public Job update(Long id, JobRequest request) {
        Job job = jobRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        job.setTitle(request.title());
        job.setDescription(request.description());
        job.setLocation(request.location());
        job.setSkills(request.skills());
        return jobRepository.save(job);
    }

    public void delete(Long id) { jobRepository.deleteById(id); }

    public Page<Job> approvedJobs(int page, int size, String sortBy) {
        return jobRepository.findByApprovedTrue(PageRequest.of(page, size, Sort.by(sortBy).descending()));
    }

    public Page<Job> search(String location, String skill, int page, int size) {
        return jobRepository.findByApprovedTrueAndLocationContainingIgnoreCaseAndSkillsContainingIgnoreCase(
                location == null ? "" : location,
                skill == null ? "" : skill,
                PageRequest.of(page, size));
    }

    public Job approve(Long id, boolean approved) {
        Job job = jobRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        job.setApproved(approved);
        return jobRepository.save(job);
    }
}
