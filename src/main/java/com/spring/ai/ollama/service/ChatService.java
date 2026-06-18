package com.spring.ai.ollama.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class ChatService {

    public final ChatClient chatClient;

    public String sendMessage(String msg) {
        String res = chatClient
                .prompt()
                .user(msg)
                .call()
                .content();
        log.info("Response: {}", res);

        return "Response: " + res;
    }
}
