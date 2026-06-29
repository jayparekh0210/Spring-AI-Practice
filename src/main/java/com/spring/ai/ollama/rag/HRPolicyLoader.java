package com.spring.ai.ollama.rag;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HRPolicyLoader {

    private final VectorStore vectorStore;

    @Value("classpath:/pdf/Socket_IT_Employee_Policy_Handbook.pdf")
    Resource policy;

    @PostConstruct
    public void loadPdf(){
        TikaDocumentReader reader = new TikaDocumentReader(policy);
        List<Document> documents = reader.get();
        TextSplitter textSplitter = TokenTextSplitter.builder()
                .withChunkSize(100)
                .withMaxNumChunks(400)
                .build();
        vectorStore.add(textSplitter.split(documents));
    }


}
