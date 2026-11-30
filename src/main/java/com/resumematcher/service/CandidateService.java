
package com.resumematcher.service;

import com.resumematcher.dto.CandidateResponse;
import com.resumematcher.entity.Candidate;
import com.resumematcher.entity.Job;
import com.resumematcher.repository.CandidateRepository;
import com.resumematcher.repository.JobRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final JobRepository jobRepository;
    private final PdfTextExtractor pdfTextExtractor;
    private final ResumeMatchingService resumeMatchingService;

    public CandidateService(
            CandidateRepository candidateRepository,
            JobRepository jobRepository,
            PdfTextExtractor pdfTextExtractor,
            ResumeMatchingService resumeMatchingService) {

        this.candidateRepository = candidateRepository;
        this.jobRepository = jobRepository;
        this.pdfTextExtractor = pdfTextExtractor;
        this.resumeMatchingService = resumeMatchingService;
    }

    // Upload resume and calculate matching score
    public CandidateResponse uploadResume(
            String name,
            String email,
            Long jobId,
            MultipartFile file) throws IOException {

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() ->
                        new RuntimeException("Job not found"));

        String resumeText = pdfTextExtractor.extractText(file);

        double calculatedScore =
                resumeMatchingService.calculateScore(
                        job.getRequiredSkills(),
                        resumeText
                );

        Candidate candidate = new Candidate();

        candidate.setName(name);
        candidate.setEmail(email);
        candidate.setResumeFilename(file.getOriginalFilename());
        candidate.setExtractedText(resumeText);

        candidate.setScore(
                BigDecimal.valueOf(calculatedScore)
                        .setScale(2, RoundingMode.HALF_UP)
        );

        candidate.setJob(job);

        Candidate savedCandidate =
                candidateRepository.save(candidate);

        return convertToResponse(savedCandidate);
    }

    // Get all candidates for a job in descending score order
    public List<CandidateResponse> getCandidatesByJob(Long jobId) {

        List<Candidate> candidates =
                candidateRepository.findByJob_IdOrderByScoreDesc(jobId);

        return candidates.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Convert Candidate entity into DTO
    private CandidateResponse convertToResponse(Candidate candidate) {

        return new CandidateResponse(
                candidate.getId(),
                candidate.getName(),
                candidate.getEmail(),
                candidate.getResumeFilename(),
                candidate.getScore(),
                candidate.getJob().getId()
        );
    }
}
