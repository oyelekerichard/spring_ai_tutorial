package com.podeum.spring_ai_tutorial.controller;


import com.podeum.spring_ai_tutorial.tools.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/ai-tool")
public class ToolController {

    private final WeatherTool weatherTool;
    private final ChatClient chatClient;


    public ToolController(WeatherTool weatherTool, ChatClient.Builder chatClient) {
        this.weatherTool = weatherTool;
        this.chatClient = chatClient.build();
    }

    @GetMapping("/weather")
    public String weatherTool(@RequestParam(name = "query") String query){

        return chatClient
                .prompt()
                .user(query)
                .tools(weatherTool)
                .call()
                .content();
    }
}
