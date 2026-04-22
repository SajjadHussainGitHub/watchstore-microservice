package com.eshop.productservice.messaging; public interface DomainEventPublisher { void publish(String eventType,Object payload);}
