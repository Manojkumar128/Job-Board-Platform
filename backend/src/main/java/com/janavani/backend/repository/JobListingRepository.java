package com.janavani.backend.repository;

import com.janavani.backend.model.JobListing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobListingRepository extends JpaRepository<JobListing, Long> {
    List<JobListing> findByTitleContainingIgnoreCase(String title);
    List<JobListing> findByLocationContainingIgnoreCase(String location);
}
