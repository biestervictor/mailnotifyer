package com.mailnotifyer.service;

import com.mailnotifyer.dto.SendMailRequest;
import com.mailnotifyer.model.Message;
import com.mailnotifyer.model.MessageStatus;
import com.mailnotifyer.repository.MessageRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MailService {

    private final JavaMailSender mailSender;
    private final MessageRepository messageRepository;

    @Value("${mailnotifyer.mail.enabled:true}")
    private boolean mailEnabled;

    @Value("${mailnotifyer.mail.from:noreply@example.com}")
    private String defaultFrom;

    @Value("${mailnotifyer.mail.replyTo:noreply@example.com}")
    private String defaultReplyTo;

    public Message sendMail(SendMailRequest request) {
        Message message = Message.builder()
                .subject(request.getSubject())
                .textContent(request.getTextContent())
                .htmlContent(request.getHtmlContent())
                .fromEmail(defaultFrom)
                .toEmails(request.getToEmails())
                .ccEmails(request.getCcEmails())
                .bccEmails(request.getBccEmails())
                .replyTo(request.getReplyTo() != null ? request.getReplyTo() : defaultReplyTo)
                .status(MessageStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        message = messageRepository.save(message);

        if (!mailEnabled) {
            log.warn("Mail sending is disabled. Message {} saved as PENDING.", message.getId());
            return message;
        }

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(defaultFrom);
            helper.setTo(request.getToEmails().toArray(new String[0]));
            helper.setSubject(request.getSubject());

            if (request.getCcEmails() != null && !request.getCcEmails().isEmpty()) {
                helper.setCc(request.getCcEmails().toArray(new String[0]));
            }
            if (request.getBccEmails() != null && !request.getBccEmails().isEmpty()) {
                helper.setBcc(request.getBccEmails().toArray(new String[0]));
            }

            String replyTo = request.getReplyTo() != null ? request.getReplyTo() : defaultReplyTo;
            helper.setReplyTo(replyTo);

            String content;
            if (request.getHtmlContent() != null && !request.getHtmlContent().isEmpty()) {
                helper.setText(request.getTextContent() != null ? request.getTextContent() : "", 
                               request.getHtmlContent());
                content = request.getHtmlContent();
            } else if (request.getTextContent() != null) {
                helper.setText(request.getTextContent());
                content = request.getTextContent();
            } else {
                content = "";
            }

            mailSender.send(mimeMessage);

            message.setStatus(MessageStatus.SENT);
            message.setSentAt(LocalDateTime.now());
            message = messageRepository.save(message);

            log.info("Email sent successfully. Message ID: {}, Subject: {}", 
                     message.getId(), message.getSubject());

        } catch (MessagingException e) {
            log.error("Failed to send email. Message ID: {}", message.getId(), e);
            message.setStatus(MessageStatus.FAILED);
            message.setErrorMessage(e.getMessage());
            message = messageRepository.save(message);
        }

        return message;
    }
}
