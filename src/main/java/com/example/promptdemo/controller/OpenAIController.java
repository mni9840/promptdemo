package com.example.promptdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.promptdemo.service.OpenAIAssistant;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class OpenAIController {
    private final OpenAIAssistant assistant;

    @GetMapping("/chat")
    public String chat(@RequestParam("userMessage") String userMessage) {
        return assistant.chat(userMessage);
    }
}
