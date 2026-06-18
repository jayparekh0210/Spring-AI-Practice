package com.spring.ai.ollama.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Slf4j
@RequiredArgsConstructor
public class StreamService {

    public final ChatClient chatClient;

    public Flux<String> getStreamData(String message){
        return chatClient
                .prompt()
                .system("You are writer")
                .user(message)
                .stream()
                .content();
    }


}
