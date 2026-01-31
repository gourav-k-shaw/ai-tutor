package com.ai_tutor.backend_java.controller;

import org.springframework.web.bind.annotation.*;

import com.ai_tutor.backend_java.client.AiServiceClient;
import com.ai_tutor.backend_java.model.AskRequest;
import com.ai_tutor.backend_java.model.AskResponse;

@RestController
@RequestMapping("/api")
public class TutorController {

    private final AiServiceClient aiServiceClient;

    public TutorController(AiServiceClient aiServiceClient) {
        this.aiServiceClient = aiServiceClient;
    }

    @PostMapping("/ask")
    public AskResponse ask(@RequestBody AskRequest request) {
        String output = aiServiceClient.generate(request.getQuestion());
        AskResponse response = new AskResponse();
        response.setAnswer(output);
        return response;
    }
}
