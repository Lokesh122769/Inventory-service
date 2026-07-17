package com.distributedecommerce.inventoryservice.publisher;

import com.distributedecommerce.inventoryservice.constants.KafkaTopics;
import com.distributedecommerce.inventoryservice.events.InventoryEvent.InventoryFailedEvent;
import com.distributedecommerce.inventoryservice.events.InventoryEvent.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public InventoryEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishInventoryReserved(InventoryReservedEvent event) {

        try {
            kafkaTemplate.send(
                    KafkaTopics.INVENTORY_RESERVED,
                    event.orderId().toString(),
                    event
            ).get();

            log.info("InventoryReservedEvent successfully sent to Kafka");
        } catch (Exception e) {
            log.error("Failed to send InventoryReservedEvent", e);
        }
    }

    public void publishInventoryFailed(InventoryFailedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.INVENTORY_FAILED,
                event.orderId().toString(),
                event
        );
    }
}
