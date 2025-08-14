package com.example.promptdemo.service;

import dev.langchain4j.service.spring.AiService;

@AiService
public interface OpenAIAssistant {
    String chat(String userMessage);
}
