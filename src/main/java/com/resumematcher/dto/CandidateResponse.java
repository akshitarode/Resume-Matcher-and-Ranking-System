
package com.resumematcher.dto;

import java.math.BigDecimal;

public class CandidateResponse {

    private Long id;
    private String name;
    private String email;
    private String resumeFilename;
    private BigDecimal score;
    private Long jobId;

    public CandidateResponse() {
    }

    public CandidateResponse(
            Long id,
            String name,
            String email,
            String resumeFilename,
            BigDecimal score,
            Long jobId) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.resumeFilename = resumeFilename;
        this.score = score;
        this.jobId = jobId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getResumeFilename() {
        return resumeFilename;
    }

    public BigDecimal getScore() {
        return score;
    }

    public Long getJobId() {
        return jobId;
    }
}
