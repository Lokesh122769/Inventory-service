package com.distributedecommerce.inventoryservice.events;

import com.distributedecommerce.inventoryservice.constants.KafkaTopics;
import com.distributedecommerce.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class OrderEventConsumer {

    private final InventoryService inventoryService;


    @KafkaListener(
            topics = KafkaTopics.ORDER_CREATED,
            groupId = "inventory-group"
    )
    public void consume(OrderCreatedEvent event) {

        log.info("Received OrderCreatedEvent {}", event.getOrderId());

        inventoryService.process(event);

    }

}
