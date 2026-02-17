package com.microservices.messaging.messaging_service.exception;

public class MessageServiceException extends RuntimeException {
    public MessageServiceException(String s) {
        super(s);
    }
}
