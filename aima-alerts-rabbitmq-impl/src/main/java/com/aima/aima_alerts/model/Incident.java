package com.aima.aima_alerts.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Incident {
    private String id = UUID.randomUUID().toString();
    private String serviceName;
    private String message;
    private LocalDateTime createdAt = LocalDateTime.now();
}

