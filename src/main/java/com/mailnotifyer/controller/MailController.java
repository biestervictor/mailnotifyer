package com.mailnotifyer.controller;

import com.mailnotifyer.dto.ApiResponse;
import com.mailnotifyer.dto.MessageResponse;
import com.mailnotifyer.dto.SendMailRequest;
import com.mailnotifyer.model.MessageStatus;
import com.mailnotifyer.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/mail")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MailController {

    private final MessageService messageService;

    @PostMapping("/send")
    public ResponseEntity<ApiResponse<MessageResponse>> sendMail(
            @Valid @RequestBody SendMailRequest request) {
        MessageResponse response = messageService.sendMail(request);
        return ResponseEntity.ok(ApiResponse.success("Email sent successfully", response));
    }

    @GetMapping("/messages")
    public ResponseEntity<ApiResponse<List<MessageResponse>>> getAllMessages() {
        List<MessageResponse> messages = messageService.getAllMessages();
        return ResponseEntity.ok(ApiResponse.success(messages));
    }

    @GetMapping("/messages/{id}")
    public ResponseEntity<ApiResponse<MessageResponse>> getMessageById(@PathVariable String id) {
        MessageResponse message = messageService.getMessageById(id);
        if (message == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ApiResponse.success(message));
    }

    @GetMapping("/messages/status/{status}")
    public ResponseEntity<ApiResponse<List<MessageResponse>>> getMessagesByStatus(
            @PathVariable MessageStatus status) {
        List<MessageResponse> messages = messageService.getMessagesByStatus(status);
        return ResponseEntity.ok(ApiResponse.success(messages));
    }
}
