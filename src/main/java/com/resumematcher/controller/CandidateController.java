
package com.resumematcher.controller;

import com.resumematcher.dto.CandidateResponse;
import com.resumematcher.service.CandidateService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // Upload resume API
    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public CandidateResponse uploadResume(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("jobId") Long jobId,
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        if (file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please upload a PDF file."
            );
        }

        return candidateService.uploadResume(
                name,
                email,
                jobId,
                file
        );
    }

    // Get ranked candidates API
    @GetMapping("/job/{jobId}")
    public List<CandidateResponse> getCandidatesByJob(
            @PathVariable Long jobId) {

        return candidateService.getCandidatesByJob(jobId);
    }
}
