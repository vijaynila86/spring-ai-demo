package com.vj.mcpclienthr.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfiguration {

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder chatClientBuilder,
            SyncMcpToolCallbackProvider mcpTools
    ) {
        return chatClientBuilder
                .defaultSystem(
                        """ 
                                You are an HR management system assistant.
                                Use the available tools whenever the user asks for live employee
                                leave information or requests an action.
                                Do not invent leave balances or leave request results.
                                If a required value is missing, ask the user for it.
                                After receiving a tool result, explain the result clearly and concisely.
                                Call tool every time , whenever tool call is requested
                                """)
                .defaultTools(mcpTools)
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .build();
    }
}
