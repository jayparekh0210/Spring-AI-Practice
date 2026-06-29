package com.spring.ai.ollama.configuration;

import com.spring.ai.ollama.advisors.TokenAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import static com.spring.ai.ollama.Prompts.SYSTEM_PROMPT;


@Configuration
public class ChatClientConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        var chatOptions = OllamaChatOptions
                .builder()
                .model(OllamaModel.LLAMA3_2_1B)
                .temperature(1.2)
                .topK(50)
                .frequencyPenalty(0.4);

        return builder
                .defaultSystem(SYSTEM_PROMPT)
                .defaultOptions(chatOptions)
                .defaultAdvisors(List.of(new SimpleLoggerAdvisor(), new TokenAdvisor()))

                .build();

    }

    @Bean
    public ChatClient chatClientWithMemory(ChatClient.Builder builder, ChatMemory chatMemory, RetrievalAugmentationAdvisor retrievalAugmentationAdvisor) {
        MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory).build();
        SimpleLoggerAdvisor simpleLoggerAdvisor = new SimpleLoggerAdvisor();
        TokenAdvisor tokenAdvisor = new TokenAdvisor();
        builder.defaultAdvisors(List.of(messageChatMemoryAdvisor, simpleLoggerAdvisor, tokenAdvisor, retrievalAugmentationAdvisor));
        return builder.build();
    }

    @Bean
    public RetrievalAugmentationAdvisor retrievalAugmentationAdvisor(VectorStore vectorStore) {
        return RetrievalAugmentationAdvisor.builder()
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .vectorStore(vectorStore)
                        .topK(3)
                        .similarityThreshold(0.5)
                        .build()
                )
                .build();

    }
}
