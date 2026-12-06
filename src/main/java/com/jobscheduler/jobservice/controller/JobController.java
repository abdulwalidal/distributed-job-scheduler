package com.jobscheduler.jobservice.controller;

import com.jobscheduler.jobservice.dto.CreateJobRequest;
import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;

    @PostMapping
    public Job createJob(@RequestBody @Valid CreateJobRequest request) {
        return jobService.createJob(request);
    }
}
