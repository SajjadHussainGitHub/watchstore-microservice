package com.eshop.orderservice.messaging; public interface DomainEventPublisher { void publish(String eventType,Object payload);}
