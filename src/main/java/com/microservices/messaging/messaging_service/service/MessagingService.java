package com.microservices.messaging.messaging_service.service;

import com.microservices.messaging.messaging_service.dto.ChatMessage;
import com.microservices.messaging.messaging_service.dto.ChatUserView;
import com.microservices.messaging.messaging_service.dto.UserProfileResponseDto;
import com.microservices.messaging.messaging_service.entity.Message;
import com.microservices.messaging.messaging_service.repo.MessageRepo;
import org.springframework.http.HttpHeaders;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class MessagingService {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final MessageRepo messageRepo;
    private final RestTemplate restTemplate;

    public MessagingService(SimpMessagingTemplate simpMessagingTemplate, MessageRepo messageRepo, RestTemplate restTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.messageRepo = messageRepo;
        this.restTemplate = restTemplate;
    }

    public void onMessageReceived(ChatMessage chatMessage) {
        simpMessagingTemplate.convertAndSend("/topic/queue/" + chatMessage.getReceiver(), chatMessage);
        Message message = new Message();
        message.setReceiver(chatMessage.getReceiver());
        message.setSender(chatMessage.getSender());
        message.setContent(chatMessage.getContent());
        message.setTimestamp(LocalDateTime.now());
        messageRepo.save(message);
    }

    public List<Message> getMessages(String user1, String user2) {
        return new ArrayList<>(messageRepo.findBySenderInAndReceiverInOrderByTimestampAsc(List.of(user1, user2), List.of(user1, user2)));
    }

//    public List<UserProfileResponseDto>

    public List<String> getUsernamesToMessage(String username) {
        List<ChatUserView> usersSorted = messageRepo.findChatUsersWithLastMessageTime(username);
        List<String> chatUsersDesc = new ArrayList<>();
        for (ChatUserView chatUser : usersSorted) {
            chatUsersDesc.add(chatUser.getOtherUser());
        }

        return chatUsersDesc;
    }
}
