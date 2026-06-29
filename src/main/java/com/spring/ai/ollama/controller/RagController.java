package com.spring.ai.ollama.controller;

import com.spring.ai.ollama.service.RagService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag")
@Slf4j
@RequiredArgsConstructor
public class RagController {

    private final RagService ragService;

    @GetMapping("/get")
    public ResponseEntity<String> getRagData(@RequestParam String message, @RequestHeader String user){
        return ResponseEntity.ok(ragService.getResponse(message, user));
    }

    @GetMapping("/getFromPdf")
    public ResponseEntity<String> getRagDataFromPdf(@RequestParam String message, @RequestHeader String user){
        return ResponseEntity.ok(ragService.getResponseFromPdf(message, user));
    }

}
