package com.example.emailnotification.constants;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum TemplateType {

    WELCOME_EMAIL("welcome-email"),
    ACCOUNT_EXPIRATION("account-expiration");

    private final String templateName;
}