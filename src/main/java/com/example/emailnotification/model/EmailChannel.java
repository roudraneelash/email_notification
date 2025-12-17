package com.example.emailnotification.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailChannel {
    String subject;
    String sender;
    String replyTo;
    boolean sendWithMailjetEnabled;
}
