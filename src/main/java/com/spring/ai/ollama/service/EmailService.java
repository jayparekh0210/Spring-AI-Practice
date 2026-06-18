package com.spring.ai.ollama.service;

import com.spring.ai.ollama.advisors.TokenAdvisor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailService {

    public final ChatClient chatClient;

    @Value("classpath:/promptTemplates/ITHelpdeskPromptTemplate.st")
    Resource emailPrompt;

    public String sendEmail(String customerName, String customerMessage) {
        return chatClient
                .prompt()

                .system("""
                        You are a customer support assistant.
                                Do not repeat the user's message.
                                Respond only with the answer
                        """)
                .user(promptUserSpec -> promptUserSpec
                        .text(emailPrompt)
                        .param("customerName", customerName)
                        .param("customerMessage", customerMessage)
                )

                .call()
                .content();



    }
}
