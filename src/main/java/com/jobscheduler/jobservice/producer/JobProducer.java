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




    // Receives a job message and tells us whether sending was successful
    public boolean publishMessage(JobMessage message) {

        try {
            // tracking object for this message
            CorrelationData correlationData = new CorrelationData();

            // sends the message to rabbitmq exchange using the routing key
            rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE,
                    RabbitMQConfig.ROUTING_KEY,
                    message,
                    correlationData);


            // waits for 5 seconds for rabbitmq
            CorrelationData.Confirm confirm = correlationData.getFuture().get(5, TimeUnit.SECONDS);

            // Checks that RabbitMQ accepted the message
            // and did not return it because no queue matched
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

    public boolean failedPublishMessage(JobMessage message) {

        try {

            CorrelationData correlationData = new CorrelationData();

            // send the failed messages to Rabbitmq exchange using the routing key
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.DLX,
                    RabbitMQConfig.DLQ_ROUTING_KEY,
                    message,
                    correlationData
            );

            //wait for specific time for rabbitmq
            CorrelationData.Confirm confirm = correlationData.getFuture().get(5, TimeUnit.SECONDS);

            if (confirm.ack() && correlationData.getReturned() == null) {
                return true;
            }
        } catch(InterruptedException e) {
            Thread.currentThread()
                    .interrupt();
            return false;
        } catch (Exception e) {
            System.err.println("Publishing failed: " + e.getMessage());
        }

        return false;




    }


}
