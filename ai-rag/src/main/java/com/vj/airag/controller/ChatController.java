package com.vj.airag.controller;


import com.vj.airag.dto.ChatRequest;
import com.vj.airag.dto.ChatResponse;
import com.vj.airag.service.RagChatService;
import com.vj.airag.service.SimpleChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final SimpleChatService chatService;
    private final RagChatService ragChatService;

    public ChatController(SimpleChatService chatService, RagChatService ragChatService) {
        this.chatService = chatService;
        this.ragChatService = ragChatService;
    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam("message") String message) {
        return ResponseEntity.ok(chatService.generateAnswer(message));
    }

    @PostMapping("/chat/rag")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return ragChatService.askQuestion(request.question());
    }



}
