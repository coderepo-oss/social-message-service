package com.microservices.messaging.messaging_service.dto;

import java.time.LocalDateTime;

public interface ChatUserView {
    String getOtherUser();
    LocalDateTime getLastMsgTime();
}
