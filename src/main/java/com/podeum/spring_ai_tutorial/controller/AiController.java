package com.podeum.spring_ai_tutorial.controller;


import com.podeum.spring_ai_tutorial.dtos.ActorFilms;
import com.podeum.spring_ai_tutorial.dtos.LanguageAnalysis;
import com.podeum.spring_ai_tutorial.dtos.ProjectIdeas;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;

@RestController
public class AiController {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/prompt1.st")
    private Resource promptResource;

    public AiController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.defaultSystem("You are a helpful AI assistant. " +
                        "You are to answer the questions related to the given domain. Any question that is asked outside of the domain," +
                        "decline it by responding to user that 'I specialize in the given domain and i cant answer any query outside it'.")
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
    public String userPrompt(@RequestParam String domain, @RequestParam String question){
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
                .call()
                .content();
    }

    @GetMapping(value = "str-output")
    public ActorFilms structuredOutput(){

        return chatClient
                .prompt()
                .user("Generate the filmography for a random user")
                .call()
                .entity(ActorFilms.class);
    }

    @GetMapping("analyze-language")
    public LanguageAnalysis analyzeLanguage(@RequestParam String language){

        var converter = new BeanOutputConverter<>(LanguageAnalysis.class);
        return chatClient
                .prompt()
                .user(u -> u.text("""
                        Analyze the programming language: {language}
                        
                        {format}
                        """).param("language", language)
                        .param("format", converter.getFormat()))
                .call()
                .entity(LanguageAnalysis.class);
    }

    @GetMapping("suggest-projects")
    public List<ProjectIdeas> parameterizdResponse(@RequestParam String techStack){

        var converter = new BeanOutputConverter<>(
                new ParameterizedTypeReference<List<ProjectIdeas>>(){}
        );

        return chatClient
                .prompt()
                .user(u -> u.text("""
                        Suggest 3 project ideas for a developer using stack: {techStack}
                        
                        {format}
                        """).param("techStack", techStack)
                        .param("format", converter.getFormat()))
                .call()
                .entity(new ParameterizedTypeReference<>() {});
    }
}

