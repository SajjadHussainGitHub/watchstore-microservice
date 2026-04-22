package com.eshop.userservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "messaging.enabled", havingValue = "true")
public class LoggingDomainEventPublisher implements DomainEventPublisher {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingDomainEventPublisher.class);

    @Override
    public void publish(String eventType, Object payload) {
        LOGGER.info("Publishing eventType={} payload={}", eventType, payload);
    }
}