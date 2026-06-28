package com.personalweb.controller;

import com.personalweb.dto.ChatRequest;
import com.personalweb.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<?> chat(@Valid @RequestBody ChatRequest request) {
        String answer = chatService.chat(
                request.getMessage(),
                request.isUseRag()
        );
        return ResponseEntity.ok(Map.of("reply", answer));
    }
}
