package com.distributedecommerce.inventoryservice.events.InventoryEvent;

import java.util.UUID;

public record InventoryReservedEvent(
        UUID orderId
) {
}
