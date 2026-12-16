package com.jobscheduler.jobservice.worker;

import com.jobscheduler.jobservice.config.RabbitMQConfig;
import com.jobscheduler.jobservice.dto.JobMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JobWorker {

    // Listen to our job.queue and call this method whenever a message arrives
    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(JobMessage message) {
        System.out.println("Received Job: " + message.getName());


        switch (message.getType()) {
            case DELAY_TASK -> {
                try {
                    Thread.sleep(Long.parseLong(message.getPayload()));
                    System.out.println("Delay Completed!");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Job was interrupted");
                }
            }
            case LOG_MESSAGE -> System.out.println("Job Output" + message.getPayload());

        }
    }
}
