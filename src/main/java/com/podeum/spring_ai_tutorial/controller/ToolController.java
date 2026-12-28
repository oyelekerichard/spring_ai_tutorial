package com.podeum.spring_ai_tutorial.controller;


import com.podeum.spring_ai_tutorial.services.UserService;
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
    private final UserService userService;


    public ToolController(WeatherTool weatherTool, ChatClient.Builder chatClient, UserService userService) {
        this.weatherTool = weatherTool;
        this.chatClient = chatClient.build();
        this.userService = userService;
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

    @GetMapping("/agent")
    public String getWeatherHandler(@RequestParam(name = "query") String query) {
        return chatClient
                .prompt()
                .user(query)
                .tools(weatherTool, userService)
                .call()
                .content();
    }

    @GetMapping("/user")
    public String getUserInfoHandler(@RequestParam(name = "query") String query) {
        return chatClient
                .prompt()
                .user(query)
                .tools(userService)
                .call()
                .content();
    }
}
