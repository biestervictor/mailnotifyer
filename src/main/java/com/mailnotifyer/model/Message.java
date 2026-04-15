package com.mailnotifyer.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "messages")
public class Message {
    @Id
    private String id;
    private String subject;
    private String textContent;
    private String htmlContent;
    private String fromEmail;
    private String fromName;
    private List<String> toEmails;
    private List<String> ccEmails;
    private List<String> bccEmails;
    private String replyTo;
    private MessageStatus status;
    private String errorMessage;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}
