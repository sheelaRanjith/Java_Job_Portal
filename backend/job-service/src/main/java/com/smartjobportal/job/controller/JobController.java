package com.smartjobportal.job.controller;

import com.smartjobportal.job.dto.JobRequest;
import com.smartjobportal.job.entity.Job;
import com.smartjobportal.job.service.JobService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job create(@Valid @RequestBody JobRequest request) { return jobService.create(request); }

    @PutMapping("/{id}")
    public Job update(@PathVariable Long id, @Valid @RequestBody JobRequest request) { return jobService.update(id, request); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { jobService.delete(id); }

    @GetMapping("/approved")
    public Page<Job> approved(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size,
                              @RequestParam(defaultValue = "createdAt") String sortBy) {
        return jobService.approvedJobs(page, size, sortBy);
    }

    @GetMapping("/search")
    public Page<Job> search(@RequestParam(required = false) String location,
                            @RequestParam(required = false) String skill,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size) {
        return jobService.search(location, skill, page, size);
    }

    @PatchMapping("/{id}/approval")
    public Job approve(@PathVariable Long id, @RequestParam boolean approved) { return jobService.approve(id, approved); }
}
