package com.jobscheduler.jobservice.scheduler;

import com.jobscheduler.jobservice.dto.JobMessage;
import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.producer.JobProducer;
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
    private final JobProducer jobProducer;

    @Scheduled(fixedDelay = 5000)
    public void processPendingJobs() {
        Instant currentTime = Instant.now();
        List<Job> readyJobs = jobRepository.findByStatusAndNextRetryAtLessThanEqual(JobStatus.PENDING, currentTime);
        for(Job job: readyJobs) {
            JobMessage jobMessage = new JobMessage();
            jobMessage.setId(job.getId());
            jobMessage.setName(job.getName());
            jobMessage.setPayload(job.getPayload());
            jobMessage.setType(job.getType());

            if(jobProducer.publishMessage(jobMessage)) {
                job.setStatus(JobStatus.QUEUED);
                jobRepository.save(job);

            }


           // System.out.println("Ready for execution: " + job.getName());
        }
    }
}
