package com.mailnotifyer.service;

import com.mailnotifyer.dto.MessageResponse;
import com.mailnotifyer.dto.SendMailRequest;
import com.mailnotifyer.model.Message;
import com.mailnotifyer.model.MessageStatus;
import com.mailnotifyer.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final MailService mailService;

    public MessageResponse sendMail(SendMailRequest request) {
        Message message = mailService.sendMail(request);
        return toResponse(message);
    }

    public List<MessageResponse> getAllMessages() {
        return messageRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<MessageResponse> getMessagesByStatus(MessageStatus status) {
        return messageRepository.findByStatusOrderByCreatedAtDesc(status)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public MessageResponse getMessageById(String id) {
        return messageRepository.findById(id)
                .map(this::toResponse)
                .orElse(null);
    }

    private MessageResponse toResponse(Message message) {
        return MessageResponse.builder()
                .id(message.getId())
                .subject(message.getSubject())
                .fromEmail(message.getFromEmail())
                .toEmails(String.join(", ", message.getToEmails()))
                .status(message.getStatus().name())
                .errorMessage(message.getErrorMessage())
                .createdAt(message.getCreatedAt())
                .sentAt(message.getSentAt())
                .build();
    }
}
