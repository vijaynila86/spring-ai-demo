package com.vj.airag.controller;


import com.vj.airag.dto.ChatRequest;
import com.vj.airag.tool.LoanTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loan-assistant")
public class LoanAssistantController {

    private static final Logger log = LoggerFactory.getLogger(LoanAssistantController.class);
    private final ChatClient chatClient;
    private final LoanTool loanTool;

    public LoanAssistantController(@Autowired ChatClient chatClient, LoanTool loanTool){
        this.chatClient = chatClient;
        this.loanTool = loanTool;
    }

    @PostMapping("/chat")
    public String chat(@RequestBody ChatRequest request){
        log.info("User asked: {}", request.question());

        return chatClient
                .prompt()
                .user(request.question())
                .tools(loanTool)
                .call()
                .content();
    }
}
