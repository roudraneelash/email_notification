package com.example.emailnotification.model;

import lombok.Data;
import java.time.LocalTime;
import java.util.UUID;

@Data
public class NotificationResponse {

    private String requestId;
    private String message;
    private LocalTime timestamp;

    public NotificationResponse(String message) {
        this.requestId= UUID.randomUUID().toString();
        this.message = message;
        this.timestamp = LocalTime.now();
    }
}