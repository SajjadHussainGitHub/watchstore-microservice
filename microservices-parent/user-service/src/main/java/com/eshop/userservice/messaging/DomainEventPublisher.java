package com.eshop.userservice.messaging;

public interface DomainEventPublisher {
    void publish(String eventType, Object payload);
}