package com.mailnotifyer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendMailRequest {
    @NotBlank(message = "Subject is required")
    private String subject;
    
    private String textContent;
    private String htmlContent;
    
    @NotBlank(message = "At least one recipient is required")
    @Email(message = "Invalid email format", regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
    private List<String> toEmails;
    
    private List<String> ccEmails;
    private List<String> bccEmails;
    
    private String replyTo;
}
