package com.spring.ai.ollama.configuration;

import com.spring.ai.ollama.advisors.TokenAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import static com.spring.ai.ollama.Prompts.SYSTEM_PROMPT;


@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        var chatOptions  = OllamaChatOptions
                .builder()
                .model(OllamaModel.LLAMA3_2_1B)
                .temperature(1.2)
                .topK(50)
                .frequencyPenalty(0.4)
                ;

        return builder
                .defaultSystem(SYSTEM_PROMPT)
                .defaultOptions(chatOptions)
                .defaultAdvisors(List.of(new SimpleLoggerAdvisor(),new TokenAdvisor()))

                .build();

    }
}
