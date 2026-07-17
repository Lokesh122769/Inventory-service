package com.distributedecommerce.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {

    private UUID eventId;

    private UUID orderId;

    private UUID customerId;

    private List<OrderItemEvent> items;

    private BigDecimal totalAmount;

    private LocalDateTime createdAt;
}