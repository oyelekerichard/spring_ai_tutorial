package com.podeum.spring_ai_tutorial.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClient, ChatMemory chatMemory){
       return chatClient
               .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory)
                       .build())
               .build();
    }

//    @Bean
//    public ChatMemory chatMemory(){
//        return MessageWindowChatMemory.builder().build();
//    }

    @Bean
    public ChatMemory chatMemory(JdbcChatMemoryRepository jdbcChatMemoryRepository){
        return MessageWindowChatMemory
                .builder()
                .chatMemoryRepository(jdbcChatMemoryRepository)
                .maxMessages(10)
                .build();
    }

    @Bean
    public ChatClient chatClientAdvisor(ChatClient.Builder chatClient){
        return chatClient
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }
}
