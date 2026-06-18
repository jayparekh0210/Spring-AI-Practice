package com.spring.ai.ollama.controller;

import com.spring.ai.ollama.service.StreamService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j

public class StreamController {

    private final StreamService streamService;

    @GetMapping("/stream")
    public Flux<String> getStreamData(@RequestParam String message){
        return streamService.getStreamData(message);
    }
}
