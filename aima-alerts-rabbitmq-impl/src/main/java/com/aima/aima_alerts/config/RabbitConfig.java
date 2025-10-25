package com.aima.aima_alerts.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String LOG_QUEUE = "logs.raw";
    public static final String INCIDENT_QUEUE = "incident.created";

    @Bean
    public Queue logQueue() {
        return new Queue(LOG_QUEUE, true);
    }

    @Bean
    public Queue incidentQueue() {
        return new Queue(INCIDENT_QUEUE, true);
    }
}