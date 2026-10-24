package com.spring.ai.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient client;

    public ChatService(OllamaChatModel model){
        client = ChatClient.create(model);
    }

    public ResponseEntity<String> chat(String prompt){
        ChatResponse chatResponse = client
                .prompt(prompt)
                .call()
                .chatResponse();
        String response = chatResponse
                .getResult()
                .getOutput()
                .getText();
        return ResponseEntity.ok(response);
    }
}
