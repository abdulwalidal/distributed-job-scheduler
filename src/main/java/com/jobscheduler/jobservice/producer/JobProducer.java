package com.jobscheduler.jobservice.producer;


import com.jobscheduler.jobservice.config.RabbitMQConfig;
import com.jobscheduler.jobservice.dto.JobMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class JobProducer {
    private final RabbitTemplate rabbitTemplate;




    public boolean publishMessage(JobMessage message) {

        try {
            CorrelationData correlationData = new CorrelationData();
            rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ROUTING_KEY,
                    message,
                    correlationData);

            CorrelationData.Confirm confirm = correlationData.getFuture().get(5, TimeUnit.SECONDS);

            if (confirm.ack() && correlationData.getReturned() == null) {
                return true;
            }

        } catch (InterruptedException e) {
            Thread.currentThread()
                    .interrupt();
            return false;
        } catch (Exception e) {
            System.err.println("Publishing failed: " + e.getMessage());

        }

        return false;

    }

}
