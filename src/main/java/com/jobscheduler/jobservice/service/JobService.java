package com.jobscheduler.jobservice.service;

import com.jobscheduler.jobservice.dto.CreateJobRequest;
import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.enums.JobType;
import com.jobscheduler.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public Job createJob(CreateJobRequest request) {
        Job job = new Job();
        job.setName(request.getName());
        job.setPayload(request.getPayload());
        job.setType(request.getType());
        job.setScheduledAt(request.getScheduledAt());
        job.setNextRetryAt(request.getScheduledAt());
        job.setStatus(JobStatus.PENDING);
        job.setCreatedAt(Instant.now());

        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobsById(UUID id) {
        return jobRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));
    }

    public List<Job> getJobsByStatus(JobStatus status) {
        return jobRepository.findByStatus(status);
    }

    public List<Job> getJobsByName(String name) {
        return jobRepository.findByName(name);
    }

    public List<Job> getJobsByType(JobType type) {
        return jobRepository.findByType(type);
    }

    public void deleteAllJobs() {
        jobRepository.deleteAll();

    }



}
