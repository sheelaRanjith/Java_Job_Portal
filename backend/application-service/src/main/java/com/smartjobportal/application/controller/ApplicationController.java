package com.smartjobportal.application.controller;

import com.smartjobportal.application.dto.ApplicationRequest;
import com.smartjobportal.application.entity.ApplicationStatus;
import com.smartjobportal.application.entity.JobApplication;
import com.smartjobportal.application.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping(value = "/apply", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public JobApplication apply(@RequestPart("payload") @Valid ApplicationRequest payload,
                                @RequestPart("resume") MultipartFile resume) {
        return applicationService.apply(payload, resume);
    }

    @GetMapping("/candidate/{candidateId}")
    public List<JobApplication> candidateApps(@PathVariable Long candidateId) { return applicationService.byCandidate(candidateId); }

    @GetMapping("/job/{jobId}")
    public List<JobApplication> jobApps(@PathVariable Long jobId) { return applicationService.byJob(jobId); }

    @PatchMapping("/{id}/status")
    public JobApplication status(@PathVariable Long id, @RequestParam ApplicationStatus status) {
        return applicationService.updateStatus(id, status);
    }

    @GetMapping("/{id}/resume")
    public Resource downloadResume(@PathVariable Long id, @RequestHeader HttpHeaders headers) {
        JobApplication app = applicationService.get(id);
        return new FileSystemResource(app.getResumePath());
    }
}
