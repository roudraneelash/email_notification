package com.example.emailnotification.controller;

import com.example.emailnotification.model.NotificationResponse;
import com.example.emailnotification.service.NotificationService;
import com.example.emailnotification.util.NotificationRequestBuilderUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Simple controller to trigger email notifications.
 */
@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // Simple health check
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Notification Service is running");
    }

    // Trigger hardcoded test email
    @GetMapping("/trigger-test-email")
    public ResponseEntity<NotificationResponse> triggerTestEmail() {

        notificationService.sendEmail(
                NotificationRequestBuilderUtil.buildWelcomeEmailRequest()
        );

        return ResponseEntity.ok(
                new NotificationResponse("Test email triggered successfully")
        );
    }
}