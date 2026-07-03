package com.janavani.backend.service;

import com.janavani.backend.model.Application;
import com.janavani.backend.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository repo;

    public ApplicationService(ApplicationRepository repo) {
        this.repo = repo;
    }

    public Application apply(Application app) {
        return repo.save(app);
    }

    public List<Application> byStatus(com.janavani.backend.enums.ApplicationStatus status) {
        return repo.findByStatus(status);
    }
}
