package com.aima.aima_alerts.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.aima.aima_alerts.config.RabbitConfig;
import com.aima.aima_alerts.model.LogEvent;
import com.aima.aima_alerts.service.RuleEvaluator;

@Service
public class LogListener {

    @Autowired
    private RuleEvaluator evaluator;
    private final ObjectMapper mapper = new ObjectMapper();

    @RabbitListener(queues = RabbitConfig.LOG_QUEUE)
    public void receiveMessage(String message) throws Exception {
        LogEvent event = mapper.readValue(message, LogEvent.class);
        System.out.println("Received log: " + event);
        evaluator.evaluate(event);
    }
}
