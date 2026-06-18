package com.spring.ai.ollama.service;

import com.spring.ai.ollama.dto.CountryCities;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.ai.converter.MapOutputConverter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class StraturedOutputService {

    public final ChatClient chatClient;



    private static final String USER_PROMPT = """
            Return ONLY a JSON object.
            
                        Example response:
            
                        {
                          "country": "India",
                          "cities": ["Mumbai", "Pune", "Bangalore"]
                        }
            
                        Country = %s
            
                        Do not wrap in markdown.
                        Do not add a schema field.
                        Do not add explanations.
                        Return only the JSON object.
                        Your response should be starts with { and not with "
                        Your response should be ends with } and not with ".
                        
        """;

    public CountryCities getCountryCities(String country) {


        return chatClient
                .prompt()
                .system("You are a helpful assistant that provides information about countries and their cities.")
                .user(USER_PROMPT.formatted(country))
                .call()
                .entity(CountryCities.class);
    }

    public String getCountryCities2(String country) {
        return chatClient
                .prompt()
                .system("You are a helpful assistant that provides information about countries and their cities.")
                .user(USER_PROMPT.formatted(country))
                .call()
                .content()

                ;
    }

    public List<String> getListOfCity(String country) {
        return chatClient
                .prompt()
                .system("You are a helpful assistant that cities name of given country.")
                .user("Give some country city in list format" +country)
                .call()
                .entity(new ListOutputConverter());
    }

    public Map<String,Object> getListOfCity() {
        return chatClient
                .prompt()
                .system("You are a helpful assistant that cities name of country.")
                .user("""
                        Return ONLY a JSON map.
                        
                        Generate 5 countries and 3 major cities for each country.

                        Format:

                        {
                          "Country1": ["City1", "City2", "City3"],
                          "Country2": ["City4", "City5", "City6"],
                          "Country3": ["City7", "City8", "City9"]
                          "Country4": ["City10", "City11", "City12"],
                          "Country5": ["City13", "City14", "City15"]
                        }

                        Do not use the countries India, USA, or Japan.
                        Do not copy the example.
                        """)
                .call()
                .entity(new MapOutputConverter());
    }

    public List<CountryCities> getListOfCountryCities(){
        return chatClient
                .prompt()
                .system("You are a helpful assistant that provides information about countries and their cities.")
                .user("Provide list of country and cities within it ")
                .call()
                .entity(new ParameterizedTypeReference<List<CountryCities>>() {});

    }
}
