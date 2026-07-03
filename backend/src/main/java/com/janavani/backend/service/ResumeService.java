package com.janavani.backend.service;

import com.janavani.backend.model.Resume;
import com.janavani.backend.model.Candidate;
import com.janavani.backend.repository.ResumeRepository;
import com.janavani.backend.repository.CandidateRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ResumeService {
    private final ResumeRepository resumeRepository;
    private final CandidateRepository candidateRepository;

    public ResumeService(ResumeRepository resumeRepository, CandidateRepository candidateRepository) {
        this.resumeRepository = resumeRepository;
        this.candidateRepository = candidateRepository;
    }

    public Resume store(MultipartFile file, String candidateName, String candidateEmail) throws IOException {
        Candidate candidate = new Candidate();
        candidate.setName(candidateName);
        candidate.setEmail(candidateEmail);
        candidate = candidateRepository.save(candidate);

        Resume r = new Resume();
        r.setFileName(file.getOriginalFilename());
        r.setContentType(file.getContentType());
        r.setData(file.getBytes());
        r.setCandidate(candidate);

        return resumeRepository.save(r);
    }

    public Resume findById(Long id) {
        return resumeRepository.findById(id).orElse(null);
    }
}
