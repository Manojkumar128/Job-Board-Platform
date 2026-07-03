package com.janavani.backend.model;

import com.janavani.backend.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private JobListing job;

    @ManyToOne
    private Candidate candidate;

    @ManyToOne
    private Resume resume;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.APPLIED;

    private OffsetDateTime appliedAt = OffsetDateTime.now();
}
