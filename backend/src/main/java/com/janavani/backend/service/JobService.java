package com.janavani.backend.service;

import com.janavani.backend.model.JobListing;
import com.janavani.backend.repository.JobListingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobListingRepository repo;

    public JobService(JobListingRepository repo) {
        this.repo = repo;
    }

    public JobListing create(JobListing job) {
        return repo.save(job);
    }

    public List<JobListing> search(String title, String location) {
        if (title != null && !title.isBlank()) return repo.findByTitleContainingIgnoreCase(title);
        if (location != null && !location.isBlank()) return repo.findByLocationContainingIgnoreCase(location);
        return repo.findAll();
    }

    public JobListing get(Long id) {
        return repo.findById(id).orElse(null);
    }
}
