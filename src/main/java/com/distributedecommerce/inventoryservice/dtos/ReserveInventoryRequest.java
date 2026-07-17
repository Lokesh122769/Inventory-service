package com.distributedecommerce.inventoryservice.dtos;


import java.util.UUID;

public record ReserveInventoryRequest(

        UUID productId,

        Integer quantity

) {
}
