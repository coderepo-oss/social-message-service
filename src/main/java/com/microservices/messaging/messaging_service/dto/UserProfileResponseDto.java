package com.microservices.messaging.messaging_service.dto;

import lombok.Data;

@Data
public class UserProfileResponseDto {
    String username;
    String bio;
    String fullName;
    String profilePic;
    int followerCount;
    int followingCount;
}
