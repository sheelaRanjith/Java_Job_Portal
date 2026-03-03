package com.smartjobportal.application.service;

import com.smartjobportal.application.dto.ApplicationRequest;
import com.smartjobportal.application.entity.ApplicationStatus;
import com.smartjobportal.application.entity.JobApplication;
import com.smartjobportal.application.exception.ResourceNotFoundException;
import com.smartjobportal.application.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository repository;
    private final FileStorageService fileStorageService;

    public ApplicationService(ApplicationRepository repository, FileStorageService fileStorageService) {
        this.repository = repository;
        this.fileStorageService = fileStorageService;
    }

    public JobApplication apply(ApplicationRequest request, MultipartFile resumeFile) {
        String resumePath = fileStorageService.storeResume(resumeFile);
        JobApplication app = JobApplication.builder()
                .jobId(request.jobId())
                .candidateId(request.candidateId())
                .resumePath(resumePath)
                .status(ApplicationStatus.APPLIED)
                .appliedAt(LocalDateTime.now())
                .build();
        return repository.save(app);
    }

    public List<JobApplication> byCandidate(Long candidateId) { return repository.findByCandidateId(candidateId); }
    public List<JobApplication> byJob(Long jobId) { return repository.findByJobId(jobId); }

    public JobApplication updateStatus(Long id, ApplicationStatus status) {
        JobApplication app = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        app.setStatus(status);
        return repository.save(app);
    }

    public JobApplication get(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Application not found")); }
}
