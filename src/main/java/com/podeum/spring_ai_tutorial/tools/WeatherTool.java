package com.podeum.spring_ai_tutorial.tools;


import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
@Slf4j
public class WeatherTool {

    private static final Logger log = LogManager.getLogger(WeatherTool.class);
    private final RestClient restClient;

    public WeatherTool(RestClient.Builder restClient) {
        this.restClient = restClient
                .baseUrl("https://api.tavily.com/search")
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    @Tool(description = "Get the current weather of a given city")
    public String getWeather(@ToolParam(description = "city name") String city){

        Map<String, Object> response =  restClient.post()
                .header("Authorization", "Bearer ...")
                .body(Map.of("query", "current weather in " +city+ " today temperature conditions",
                        "include_answer", true))
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        Object answer = response != null ? response.get("answer") : null;

        log.info("testing slf4j logging");
        return answer != null ? answer.toString() : String.valueOf(response);
    }
}
