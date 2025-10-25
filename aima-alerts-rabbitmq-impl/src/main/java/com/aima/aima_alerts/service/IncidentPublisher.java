package com.aima.aima_alerts.service;

import com.aima.aima_alerts.config.RabbitConfig;
import com.aima.aima_alerts.model.Incident;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IncidentPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void publishIncident(Incident incident) {
        rabbitTemplate.convertAndSend(RabbitConfig.INCIDENT_QUEUE, incident);
        System.out.println("Published incident: " + incident);
    }
}
