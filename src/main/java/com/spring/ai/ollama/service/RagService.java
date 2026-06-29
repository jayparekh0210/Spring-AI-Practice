package com.spring.ai.ollama.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class RagService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:/promptTemplates/RandomDataPromptTemplate.st")
    Resource ragPrompt;

    @Value("classpath:/promptTemplates/RagPdfPromptTemplate.st")
    Resource hrPolicyPrompt;

    public RagService(@Qualifier("chatClientWithMemory") ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    public String getResponse(String question, String username){
//        SearchRequest searchRequest = SearchRequest.builder().query(question).topK(3).similarityThreshold(0.5).build();
//        List<Document> documents = vectorStore.similaritySearch(searchRequest);
//        String similarDocs = documents.stream().map(Document::getText).collect(Collectors.joining(System.lineSeparator()));


        return chatClient.prompt()
//                .system(promptSystemSpec -> promptSystemSpec.text(ragPrompt)
//                        .param("context", similarDocs))
                .advisors(advisorSpec ->
                        advisorSpec.param(ChatMemory.CONVERSATION_ID, username))
                .user(question)
                .call()
                .content();

    }


    public String getResponseFromPdf(String question, String username){
        // configured in advisor bean so commented out
//        SearchRequest searchRequest = SearchRequest.builder().query(question).topK(3).similarityThreshold(0.5).build();
//        List<Document> documents = vectorStore.similaritySearch(searchRequest);
//        String similarDocs = documents.stream().map(Document::getText).collect(Collectors.joining(System.lineSeparator()));

        return chatClient.prompt()
//                .system(promptSystemSpec -> promptSystemSpec.text(hrPolicyPrompt)
//                        .param("context", similarDocs))
                .advisors(advisorSpec ->
                        advisorSpec.param(ChatMemory.CONVERSATION_ID, username))
                .user(question)
                .call()
                .content();



    }


}
