package com.mailnotifyer.controller;

import com.mailnotifyer.dto.SendMailRequest;
import com.mailnotifyer.model.MessageStatus;
import com.mailnotifyer.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final MessageService messageService;

    @GetMapping("/")
    public String index(Model model,
                        @RequestParam(required = false) MessageStatus statusFilter) {
        if (statusFilter != null) {
            model.addAttribute("messages", messageService.getMessagesByStatus(statusFilter));
            model.addAttribute("statusFilter", statusFilter);
        } else {
            model.addAttribute("messages", messageService.getAllMessages());
        }
        model.addAttribute("sendMailRequest", new SendMailRequest());
        return "index";
    }

    @PostMapping("/send")
    public String sendMail(@ModelAttribute SendMailRequest request, 
                           RedirectAttributes redirectAttributes) {
        try {
            var response = messageService.sendMail(request);
            if (response.getStatus().equals("SENT")) {
                redirectAttributes.addFlashAttribute("success", 
                    "Email sent successfully to: " + String.join(", ", request.getToEmails()));
            } else if (response.getStatus().equals("PENDING")) {
                redirectAttributes.addFlashAttribute("warning", 
                    "Email saved (mail disabled): " + response.getSubject());
            } else {
                redirectAttributes.addFlashAttribute("error", 
                    "Failed to send email: " + response.getErrorMessage());
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
        }
        return "redirect:/";
    }

    @GetMapping("/health")
    @ResponseBody
    public String health() {
        return "OK";
    }
}
