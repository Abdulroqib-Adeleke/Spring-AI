package com.spring.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private ChatClient client;

    public ChatController(OllamaChatModel model){
        client = ChatClient.create(model);
    }

    @GetMapping("/{prompt}")
    public ResponseEntity<String> chat(@PathVariable String prompt){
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
