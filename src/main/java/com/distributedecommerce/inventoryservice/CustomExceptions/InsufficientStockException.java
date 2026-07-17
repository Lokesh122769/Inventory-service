package com.distributedecommerce.inventoryservice.CustomExceptions;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@RequiredArgsConstructor
@Getter
public class InsufficientStockException extends RuntimeException {

    private final UUID productId;
    private final Integer requestedQuantity;
    private final Integer availableQuantity;

    // constructor + getters
}
