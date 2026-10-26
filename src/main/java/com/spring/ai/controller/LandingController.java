package com.spring.ai.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LandingController {

    @GetMapping("/")
    public String landing() {
        return "Welcome to the AI Chat App" +
                "\n\n" +
                "Available endpoints:\n" +
                "- GET /api/chat/{prompt} - Send a message to the AI" +
                "\n\n" +
                "Or you can use the Swagger UI to explore the API: /swagger-ui/index.html";
    }
}
