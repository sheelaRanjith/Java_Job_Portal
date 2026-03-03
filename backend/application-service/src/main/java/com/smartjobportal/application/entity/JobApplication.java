package com.smartjobportal.application.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class JobApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private Long jobId;
    @Column(nullable = false) private Long candidateId;
    @Column(nullable = false) private String resumePath;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false) private ApplicationStatus status;
    @Column(nullable = false) private LocalDateTime appliedAt;
}
