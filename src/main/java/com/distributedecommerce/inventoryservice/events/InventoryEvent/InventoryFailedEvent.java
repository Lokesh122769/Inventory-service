package com.distributedecommerce.inventoryservice.events.InventoryEvent;

import java.util.UUID;

public record InventoryFailedEvent(
        UUID orderId,
        InventoryFailureType type,
        Integer requestedQuantity,
        Integer availableQuantity
) {
}
