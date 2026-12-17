package com.jobscheduler.jobservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;

@Configuration
public class RabbitMQConfig {
    public static final String QUEUE = "job.queue";
    public static final String EXCHANGE = "job.exchange";
    public static final String ROUTING_KEY = "job.execute";

    public static final String DLQ = "job.dlq";
    public static final String DLX = "job.dlx";
    public static final String DLQ_ROUTING_KEY = "job.failed";

    @Bean
    public Queue deadLetterQueue() {
        return new Queue(DLQ, true);
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(DLX);
    }

    @Bean
    public Binding deadLetterBindings(
            @Qualifier("deadLetterQueue") Queue deadLetterQueue,
            @Qualifier("deadLetterExchange") DirectExchange deadLetterExchange) {
        return BindingBuilder.bind(deadLetterQueue)
                .to(deadLetterExchange)
                .with(DLQ_ROUTING_KEY);

    }



    @Bean
    public Queue jobQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public DirectExchange jobExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Binding jobBinding(
            @Qualifier("jobQueue") Queue jobQueue,
            @Qualifier("jobExchange") DirectExchange jobExchange) {
        return BindingBuilder.bind(jobQueue)
                .to(jobExchange)
                .with(ROUTING_KEY);

    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

}
