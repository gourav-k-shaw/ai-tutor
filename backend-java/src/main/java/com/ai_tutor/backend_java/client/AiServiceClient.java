package com.ai_tutor.backend_java.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AiServiceClient {

    private final RestTemplate restTemplate;

    public AiServiceClient() {
        this.restTemplate = new RestTemplate();
    }

    public String generate(String prompt) {
        String url = "http://ai-service:8000/generate";

        Map<String, String> request = Map.of(
                "prompt", prompt);

        Map<?, ?> response = restTemplate.postForObject(
                url,
                request,
                Map.class);

        return (String) response.get("output");
    }
}
