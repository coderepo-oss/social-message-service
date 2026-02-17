package com.microservices.messaging.messaging_service.controller;

import com.microservices.messaging.messaging_service.dto.ChatMessage;
import com.microservices.messaging.messaging_service.entity.Message;
import com.microservices.messaging.messaging_service.service.MessagingService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MessageController {

    private final MessagingService messageService;

    public MessageController(MessagingService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("test")
    public String test() {
        return "hi";
    }

    @MessageMapping("/chat")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) {
        messageService.onMessageReceived(chatMessage);
        return chatMessage;
    }

    @GetMapping("/messages")
    public List<Message> getMessages(@RequestParam String user1, @RequestParam String user2){
        return messageService.getMessages(user1, user2);
    }

    @GetMapping("/messageusers/{username}")
    public List<String> getUsersToMessage(@PathVariable String username){
        return messageService.getUsernamesToMessage(username);
    }
}
