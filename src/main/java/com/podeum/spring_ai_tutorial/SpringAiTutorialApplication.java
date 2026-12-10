package com.podeum.spring_ai_tutorial;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringAiTutorialApplication // implements CommandLineRunner {


//    ChatClient chatClient;
//
//    public SpringAiTutorialApplication(ChatClient.Builder chatClientBuilder) {
//        chatClient = chatClientBuilder.build();
//    }
    public static void main(String[] args) {
        SpringApplication.run(SpringAiTutorialApplication.class, args);
    }

//    @Override
//    public void run(String... args) throws Exception {
//
//        String promptText = "can you teach me spring ai";
//        ChatClient.ChatClientRequestSpec requestSpec = chatClient.prompt();
//
//        ChatClient.CallResponseSpec callResponseSpec = requestSpec.call();
//        System.out.println(callResponseSpec);
//    }

}
