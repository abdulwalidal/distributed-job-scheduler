package com.jobscheduler.jobservice.controller;

import com.jobscheduler.jobservice.dto.CreateJobRequest;
import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.enums.JobType;
import com.jobscheduler.jobservice.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;

    @PostMapping
    public Job createJob(@RequestBody @Valid CreateJobRequest request) {
        return jobService.createJob(request);
    }
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/id/{id}")
    public Job getJobById(@PathVariable UUID id) {
        return jobService.getJobsById(id);
    }

    @GetMapping("/status/{status}")
    public List<Job> getJobByStatus(@PathVariable JobStatus status) {
        return jobService.getJobsByStatus(status);
    }
    @GetMapping("/type/{type}")
    public List<Job> getJobsByType(@PathVariable JobType type) {
        return jobService.getJobsByType(type);
    }

    @GetMapping("/name/{name}")
    public List<Job> getJobsByName(@PathVariable String name) {
        return jobService.getJobsByName(name);
    }

    @DeleteMapping
    public void deleteJob() {
        jobService.deleteAllJobs();
    }



}
