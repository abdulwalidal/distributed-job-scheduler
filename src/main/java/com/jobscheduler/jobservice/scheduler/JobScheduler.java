package com.jobscheduler.jobservice.scheduler;

import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JobScheduler {

    private final JobRepository jobRepository;
    private final JobScheduler jobScheduler;

    @Scheduled(fixedDelay = 5000)
    public void processPendingJobs() {
        Instant currentTime = Instant.now();
        List<Job> readyJobs = jobRepository.findByStatusAndScheduledAtLessThanEqual(JobStatus.PENDING, currentTime);
        for(Job job: readyJobs) {
            System.out.println("Ready for execution: " + job.getName());
        }
    }
}
