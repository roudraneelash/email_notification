package com.example.emailnotification.util;

import com.example.emailnotification.model.EmailChannel;
import com.example.emailnotification.model.NotificationRequestModel;
import com.example.emailnotification.model.Recipients;
import com.example.emailnotification.constants.TemplateType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NotificationRequestBuilderUtil {

    private NotificationRequestBuilderUtil() {
    }
    public static NotificationRequestModel buildWelcomeEmailRequest() {

        // ---- user object for Thymeleaf ----
        Map<String, Object> user = new HashMap<>();
        user.put("name", "Roudraneel");
        user.put("username", "roudraneel_ash");

        // ---- Thymeleaf context ----
        Map<String, Object> context = new HashMap<>();
        context.put("user", user);
        context.put("verificationUrl", "https://example.com/verify?token=12345");

        // ---- Recipient ----
        Recipients recipient = new Recipients(
                new Recipients.EmailDetails("ashroudra25@gmail.com", "Roudraneel")
        );

        // ---- Email channel configuration ----
        EmailChannel emailChannel = new EmailChannel();
        emailChannel.setSubject("Welcome to Our Platform");
        emailChannel.setSender("no-reply@yourapp.com");
        emailChannel.setReplyTo("support@yourapp.com");
        emailChannel.setSendWithMailjetEnabled(false);

        return NotificationRequestModel.builder()
                .templateType(TemplateType.WELCOME_EMAIL)
                .emailChannel(emailChannel)
                .notificationContext(context)
                .recipientsList(List.of(recipient))
                .build();
    }
}