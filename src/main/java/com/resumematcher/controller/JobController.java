
package com.resumematcher.controller;

import com.resumematcher.dto.JobResponse;
import com.resumematcher.entity.Job;
import com.resumematcher.service.JobService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // Create a new job
    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobService.createJob(job);
    }

    // Get all jobs without nested candidate data
    @GetMapping
    public List<JobResponse> getAllJobs() {

        return jobService.getAllJobs()
                .stream()
                .map(job -> new JobResponse(
                        job.getId(),
                        job.getTitle(),
                        job.getDescription(),
                        job.getRequiredSkills()
                ))
                .toList();
    }
}
