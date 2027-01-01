package com.vj.airag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SimpleChatService {

    private final ChatClient chatClient;

    public SimpleChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String generateAnswer(String message){
       return chatClient
                .prompt()
                .system("You are a java expert who answers java queries in with detailed concept explaining and example")
                .user(message)
                .call()
                .content();
    }
}
