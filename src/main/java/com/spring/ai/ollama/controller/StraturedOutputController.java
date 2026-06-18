package com.spring.ai.ollama.controller;
import com.spring.ai.ollama.dto.CountryCities;
import com.spring.ai.ollama.service.StraturedOutputService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class StraturedOutputController {

    private final StraturedOutputService straturedOutputService;

    @GetMapping("/city")
    public ResponseEntity<CountryCities> getCountryCities(@RequestParam String country){
        return ResponseEntity.ok(straturedOutputService.getCountryCities(country));
    }

    @GetMapping("/cityString")
    public ResponseEntity<String> getCountryCitiesString(@RequestParam String country){
        return ResponseEntity.ok(straturedOutputService.getCountryCities2(country));
    }

    @GetMapping("/test")
    public CountryCities test(){
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(
                """
                {
                  "country": "India",
                  "cities": ["Mumbai", "Pune", "Bangalore"]
                }
                """,
                CountryCities.class
        );
    }

    @GetMapping("/list")
    public ResponseEntity<List<String>> getListOfCity(@RequestParam String country){
        return ResponseEntity.ok(straturedOutputService.getListOfCity(country));
    }

    @GetMapping("/map")
    public ResponseEntity<Map<String,Object>> getMapOfCity(){
        return ResponseEntity.ok(straturedOutputService.getListOfCity());
    }
}
