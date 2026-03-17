package com.basket.productapi.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.basket.productapi.service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {

	@Autowired
    ChatService chatService;

    @PostMapping
    public ResponseEntity<?> chat(@RequestBody Map<String, String> body) {

        try {

            String message = body.get("message");

            if (message == null || message.isBlank()) {
                return ResponseEntity.badRequest().body("Message cannot be empty");
            }

            String reply = chatService.askAI(message);

            return ResponseEntity.ok(reply);

        } catch (Exception e) {

            return ResponseEntity.status(500)
                    .body("AI service error: " + e.getMessage());
        }
    }
}