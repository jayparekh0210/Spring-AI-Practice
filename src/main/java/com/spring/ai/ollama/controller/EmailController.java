package com.spring.ai.ollama.controller;

import com.spring.ai.ollama.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class EmailController {

    public final EmailService emailService;

    @PostMapping("/email")
    public String sendMessage(@RequestParam String costumerName, @RequestParam String customerMessage) {
        return emailService.sendEmail(costumerName,customerMessage);
    }
}
