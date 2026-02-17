package com.microservices.messaging.messaging_service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "messages",
        indexes = {
                @Index(name = "idx_sender", columnList = "sender"),
                @Index(name = "idx_receiver", columnList = "receiver"),
                @Index(name = "idx_timestamp", columnList = "timestamp"),
                @Index(name = "idx_sender_receiver_time", columnList = "sender, receiver, timestamp")
        })
@Data

public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sender;

    @Column(nullable = false)
    private String receiver;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    @Column(nullable = false)
    private String status = "SENT";
    // SENT, DELIVERED, READ
}
