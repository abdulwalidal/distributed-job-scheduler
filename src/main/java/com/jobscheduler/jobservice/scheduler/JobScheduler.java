package com.jobscheduler.jobservice.scheduler;

import com.jobscheduler.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JobScheduler {

    private final JobRepository jobRepository;

    @Scheduled(fixedDelay = 5000)
    public void processPendingJobs() {
        System.out.println("it will execute after every 5 second");

    }
}
