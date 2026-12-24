package com.podeum.spring_ai_tutorial.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient openAiChatClient(ChatModel chatModel){
       return ChatClient.create(chatModel);
    }

}
