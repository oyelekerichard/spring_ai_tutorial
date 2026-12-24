package com.podeum.spring_ai_tutorial.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Map;

@RestController
public class AiController {

    private final ChatClient chatClient;

    @Value("classpath:/prompts.prompt1.st")
    private Resource promptResource;

    public AiController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.defaultSystem("")
                                    .build();
    }

    @GetMapping("askAi/{que}")
    public String askAi(@PathVariable String que){

        return chatClient
                .prompt()
                .call()
                .content();
    }

    @GetMapping(value = "stream-test", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> promptTemplateUsage(@RequestParam String domain, @RequestParam String question){

        PromptTemplate promptTemplate = new PromptTemplate(promptResource);

        Prompt prompt = promptTemplate.create(Map.of("domain", domain, "question", question));

        return chatClient
                .prompt(prompt)
                .stream()
                .content();
    }

    @GetMapping(value = "user-prompt")
    public Flux<String> userPrompt(@RequestParam String domain, @RequestParam String question){
         String promptTemplate = """
                 You are a world class expert in {domain}.
                 Answer the following question clearly and concisely.
                 Question: {question}
                 """;

        return chatClient
                .prompt()
                .user(u -> u.text(promptTemplate)
                        .param("domain", domain)
                        .param("question", question))
                .stream()
                .content();
    }
}
