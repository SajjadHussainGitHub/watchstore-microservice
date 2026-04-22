package com.eshop.userservice.messaging;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "messaging.enabled", havingValue = "false", matchIfMissing = true)
public class NoopDomainEventPublisher implements DomainEventPublisher {

    @Override
    public void publish(String eventType, Object payload) {
        // No-op fallback when messaging is disabled.
    }
}