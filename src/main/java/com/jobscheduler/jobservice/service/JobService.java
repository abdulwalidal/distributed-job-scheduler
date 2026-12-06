package com.jobscheduler.jobservice.service;

import com.jobscheduler.jobservice.dto.CreateJobRequest;
import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;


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
        job.setStatus(JobStatus.PENDING);
        job.setCreatedAt(Instant.now());

        return jobRepository.save(job);
    }

}
