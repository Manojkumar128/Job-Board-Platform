package com.janavani.backend.controller;

import com.janavani.backend.model.JobListing;
import com.janavani.backend.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<JobListing> create(@RequestBody JobListing job) {
        return ResponseEntity.ok(service.create(job));
    }

    @GetMapping
    public ResponseEntity<List<JobListing>> search(@RequestParam(required = false) String title,
                                                  @RequestParam(required = false) String location) {
        return ResponseEntity.ok(service.search(title, location));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobListing> get(@PathVariable Long id) {
        JobListing j = service.get(id);
        if (j == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(j);
    }
}
