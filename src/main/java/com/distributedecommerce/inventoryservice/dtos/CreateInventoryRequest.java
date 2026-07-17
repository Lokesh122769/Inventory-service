package com.distributedecommerce.inventoryservice.dtos;

import java.util.UUID;

public record CreateInventoryRequest(
        UUID productId,
        String productName,
        Integer quantity
)
{ }
