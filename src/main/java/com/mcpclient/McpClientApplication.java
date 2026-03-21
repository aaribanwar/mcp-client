package com.mcpclient;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class McpClientApplication {

    private static final Logger logger = LoggerFactory.getLogger(McpClientApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(McpClientApplication.class, args);
    }


    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }

    @Bean
    @Order(1)
    CommandLineRunner weatherRunner(ChatClient chatClient, ToolCallbackProvider mcpToolProvider) {
        return args -> {
            String prompt = """
                Use the weather MCP tool to get the current temperature.
                Do not answer from memory.
               What is the weather in Bengaluru?
               What is the weather in Delhi?
               What is the weather in Madrid?
               What is the weather in SunnyVale?
                """;
            String response = chatClient.prompt(prompt)
                    .toolCallbacks(mcpToolProvider)
                    .call()
                    .content();

            logger.info("WEATHER RUNNER RESPONSE: {}", response);
        };
    }

    @Bean
    @Order(2)
    CommandLineRunner ragVerificationRunner(ChatClient chatClient, ToolCallbackProvider mcpToolProvider) {
        return args -> {
            String prompt = "How can I use SSL bundles in Spring Boot?";
            String response = chatClient.prompt(prompt)
                    .toolCallbacks(mcpToolProvider)
                    .call()
                    .content();

            logger.info("RAG VERIFY RUNNER RESPONSE: {}", response);
        };
    }

}
