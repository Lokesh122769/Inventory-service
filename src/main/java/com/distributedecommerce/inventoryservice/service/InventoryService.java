package com.distributedecommerce.inventoryservice.service;


import com.distributedecommerce.inventoryservice.dtos.CreateInventoryRequest;
import com.distributedecommerce.inventoryservice.dtos.ReserveInventoryRequest;
import com.distributedecommerce.inventoryservice.events.OrderCreatedEvent;

import java.util.UUID;

public interface InventoryService {

    UUID createInventory(CreateInventoryRequest request);

    void reserveInventory(ReserveInventoryRequest request);

    void process(OrderCreatedEvent event);
}
