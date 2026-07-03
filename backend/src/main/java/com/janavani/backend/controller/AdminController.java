package com.janavani.backend.controller;

import com.janavani.backend.repository.ApplicationRepository;
import com.janavani.backend.repository.CandidateRepository;
import com.janavani.backend.repository.JobListingRepository;
import com.janavani.backend.repository.EmployerRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final JobListingRepository jobRepo;
    private final ApplicationRepository appRepo;
    private final CandidateRepository candidateRepo;
    private final EmployerRepository employerRepo;

    public AdminController(JobListingRepository jobRepo, ApplicationRepository appRepo, CandidateRepository candidateRepo, EmployerRepository employerRepo) {
        this.jobRepo = jobRepo;
        this.appRepo = appRepo;
        this.candidateRepo = candidateRepo;
        this.employerRepo = employerRepo;
    }

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return Map.of(
                "jobs", jobRepo.count(),
                "applications", appRepo.count(),
                "candidates", candidateRepo.count(),
                "employers", employerRepo.count()
        );
    }
}
