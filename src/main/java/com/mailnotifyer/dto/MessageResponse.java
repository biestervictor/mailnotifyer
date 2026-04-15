package com.mailnotifyer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponse {
    private String id;
    private String subject;
    private String fromEmail;
    private String toEmails;
    private String status;
    private String errorMessage;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}
