package com.mcpclient;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpClientApplication.class, args);
    }


    @Bean
    ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }

    @Bean
    CommandLineRunner runner(ChatClient chatClient, ToolCallbackProvider mcpToolProvider) {
        return args -> {
            String prompt = "What is the weather in Bengaluru right now?";
            String response = chatClient.prompt(prompt)
                    .toolCallbacks(mcpToolProvider)
                    .call()
                    .content();

            System.out.println(response);
        };
    }

}
