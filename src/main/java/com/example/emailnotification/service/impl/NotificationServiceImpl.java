package com.example.emailnotification.service.impl;

import com.example.emailnotification.model.NotificationRequestModel;
import com.example.emailnotification.model.Recipients;
import com.example.emailnotification.service.NotificationService;

import java.nio.charset.StandardCharsets;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Value("${email.sender.address}")
    private String senderEmail;

    @Override
    public void sendEmail(NotificationRequestModel request) {

        for (Recipients recipient : request.getRecipientsList()) {
            try {
                MimeMessage message = mailSender.createMimeMessage();

                MimeMessageHelper helper = new MimeMessageHelper(
                        message,
                        MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                        StandardCharsets.UTF_8.name()
                );

                Context context = new Context();
                context.setVariables(request.getNotificationContext());

                String html = templateEngine.process(
                        "emails/" + request.getTemplateType().getTemplateName(),
                        context
                );

                helper.setFrom(senderEmail);
                helper.setTo(recipient.getEmail().getAddress());
                helper.setSubject(request.getEmailChannel().getSubject());
                helper.setText(html, true);

                mailSender.send(message);

            } catch (Exception e) {
                log.error("Email send failed", e);
            }
        }
    }
}