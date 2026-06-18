package com.spring.ai.ollama.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class LeavePolicyService {

    public final ChatClient chatClient;

    @Value("classpath:/promptTemplates/LeavePolicy.st")
    Resource leavePolicyPrompt;

    public String getLeavePolicy(String message) {
        return chatClient
                .prompt()
                .system(leavePolicyPrompt)
                .user(message)
                .call()
                .content();

    }
}
