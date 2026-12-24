package com.podeum.spring_ai_tutorial.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {

    ChatClient chatClient;

    public AiController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("askAi/{que}")
    public String askAi(@PathVariable String que){

        return chatClient
                .prompt()
                .call()
                .content();
    }
}
