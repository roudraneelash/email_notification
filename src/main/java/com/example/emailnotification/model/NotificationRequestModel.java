package com.example.emailnotification.model;

import com.example.emailnotification.constants.TemplateType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request model for sending email notifications")
public class NotificationRequestModel {
    private String name;
    @NotNull
    private List<@Valid Recipients> recipientsList;
    // here in context we recieve the data according to the model defined in domain-api
    private Map<String, Object> notificationContext;
    @NotBlank
    private TemplateType templateType;
    private EmailChannel emailChannel;
}