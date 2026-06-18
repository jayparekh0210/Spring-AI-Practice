package com.spring.ai.ollama.controller;

import com.spring.ai.ollama.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class ChatController {
    public final ChatService chatService;

    @PostMapping("/chat")
    public String sendMessage(@RequestBody String message) {
       return chatService.sendMessage(message);
    }


}
