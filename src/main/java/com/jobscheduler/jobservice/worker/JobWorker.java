package com.jobscheduler.jobservice.worker;

import com.jobscheduler.jobservice.config.RabbitMQConfig;
import com.jobscheduler.jobservice.dto.JobMessage;
import com.jobscheduler.jobservice.entity.Job;
import com.jobscheduler.jobservice.enums.JobStatus;
import com.jobscheduler.jobservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class JobWorker {

    private final JobRepository jobRepository;

    // Listen to our job.queue and call this method whenever a message arrives
    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(JobMessage message) {
        System.out.println("Received Job: " + message.getName());
        Job job = jobRepository.findById(message.getId())
                .orElseThrow(()-> new RuntimeException("Job not found"));


        try {
            switch (message.getType()) {
                case DELAY_TASK -> {
                    try {
                        Thread.sleep(Long.parseLong(message.getPayload()));
                        System.out.println("Delay Completed!");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Job was interrupted", e);
                    }
                }
                case LOG_MESSAGE -> System.out.println("Job Output: " + message.getPayload());
            }
            job.setStatus(JobStatus.COMPLETED);
            jobRepository.save(job);
        } catch (Exception e) {
            System.out.println("Job execution failed: " + e.getMessage());
            job.setRetryCount(job.getRetryCount() + 1);
            if(job.getRetryCount() <=3) {
                job.setStatus(JobStatus.PENDING);

                // Retry after 10 seconds
                job.setNextRetryAt(Instant.now().plusSeconds(10));
                System.out.println("Retry scheduled: " + job.getName());
            } else {
                job.setStatus(JobStatus.FAILED);

                System.out.println("Maximum retries reached: " + job.getName());

            }



        }

        jobRepository.save(job);
    }
}
