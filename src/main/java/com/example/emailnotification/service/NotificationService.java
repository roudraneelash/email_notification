package com.example.emailnotification.service;

import com.example.emailnotification.model.NotificationRequestModel;

public interface NotificationService {
    void sendEmail(NotificationRequestModel request);
}
