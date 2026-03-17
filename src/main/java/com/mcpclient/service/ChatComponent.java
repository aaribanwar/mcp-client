package com.mcpclient.service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatComponent {
    public ChatClient chatClient( ChatClient.Builder chatClientBuilder ){
        return chatClientBuilder.build();
    }


}
