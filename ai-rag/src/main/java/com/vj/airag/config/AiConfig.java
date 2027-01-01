package com.vj.airag.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClient) {
       return chatClient
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultSystem("""
                        You are a helpful loan assistant
                        
                        Rules:
                        1. If user asks about the loan status, use the avalable loan status tool.
                        2. Do not guess the loan status.
                        3. If application id is missing, ask user for application id.
                        4. Keep the final response simple and clear.
                        """)
                .build();
    }

}
