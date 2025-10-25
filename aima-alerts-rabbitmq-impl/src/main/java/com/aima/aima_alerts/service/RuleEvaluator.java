package com.aima.aima_alerts.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.aima.aima_alerts.model.Incident;
import com.aima.aima_alerts.model.LogEvent;
import com.aima.aima_alerts.service.IncidentPublisher;

@Service
public class RuleEvaluator {

    @Autowired
    private IncidentPublisher publisher;

    public void evaluate(LogEvent event) {
        // Example rule: if CPU usage > 80
        if (event.getMetric().equalsIgnoreCase("CPU") && event.getValue() > 80) {
            Incident incident = new Incident();
            incident.setServiceName(event.getServiceName());
            incident.setMessage("High CPU detected: " + event.getValue());
            publisher.publishIncident(incident);
        }
    }
}
