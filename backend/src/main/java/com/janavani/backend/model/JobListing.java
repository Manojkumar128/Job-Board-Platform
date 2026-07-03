package com.janavani.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "job_listings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobListing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 4000)
    private String description;

    private String location;
    private String salary;

    @ManyToOne
    private Employer employer;

    private OffsetDateTime createdAt = OffsetDateTime.now();
    private boolean active = true;
}
