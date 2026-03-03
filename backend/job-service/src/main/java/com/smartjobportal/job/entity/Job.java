package com.smartjobportal.job.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String title;
    @Column(nullable = false, length = 2000) private String description;
    @Column(nullable = false) private String location;
    @Column(nullable = false) private String skills;
    @Column(nullable = false) private Long employerId;
    @Column(nullable = false) private boolean approved;
    @Column(nullable = false) private LocalDateTime createdAt;
}
