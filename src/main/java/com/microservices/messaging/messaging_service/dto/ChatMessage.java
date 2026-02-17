package com.microservices.messaging.messaging_service.dto;

import lombok.Data;

@Data
public class ChatMessage {
    String receiver;
    String sender;
    String content;
}
