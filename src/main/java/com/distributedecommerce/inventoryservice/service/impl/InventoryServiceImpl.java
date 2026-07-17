package com.distributedecommerce.inventoryservice.service.impl;


import com.distributedecommerce.inventoryservice.CustomExceptions.InsufficientStockException;
import com.distributedecommerce.inventoryservice.dtos.CreateInventoryRequest;
import com.distributedecommerce.inventoryservice.dtos.ReserveInventoryRequest;
import com.distributedecommerce.inventoryservice.entity.Inventory;
import com.distributedecommerce.inventoryservice.events.InventoryEvent.InventoryFailedEvent;
import com.distributedecommerce.inventoryservice.events.InventoryEvent.InventoryFailureType;
import com.distributedecommerce.inventoryservice.events.InventoryEvent.InventoryReservedEvent;
import com.distributedecommerce.inventoryservice.events.OrderCreatedEvent;
import com.distributedecommerce.inventoryservice.events.OrderItemEvent;
import com.distributedecommerce.inventoryservice.publisher.InventoryEventPublisher;
import com.distributedecommerce.inventoryservice.repo.InventoryRepository;
import com.distributedecommerce.inventoryservice.service.InventoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository repository;

    private final InventoryEventPublisher publisher;

    public InventoryServiceImpl(InventoryRepository repository, InventoryEventPublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    @Override
    public UUID createInventory(CreateInventoryRequest request) {

        Inventory inventory =
                Inventory.create(
                        request.productId(),
                        request.productName(),
                        request.quantity()
                );

        repository.save(inventory);

        return inventory.getId();
    }

    @Override
    public void reserveInventory(ReserveInventoryRequest request) {

        Inventory inventory =
                repository.findByProductId(request.productId())
                        .orElseThrow(() ->
                                new IllegalArgumentException("Product not found."));

        inventory.reserve(request.quantity());
    }

    @Override
    public void process(OrderCreatedEvent event) {

        try {

            log.info("Started processing order {}", event.getOrderId());

            for (OrderItemEvent item : event.getItems()) {

                log.info("Processing product {}", item.getProductId());

                Inventory inventory = repository.findByProductId(item.getProductId())
                        .orElseThrow(() -> new IllegalArgumentException("Product not found."));

                log.info("Inventory found");

                inventory.reserve(item.getQuantity());

                log.info("Reserved {}", item.getProductId());
            }

            log.info("Publishing InventoryReservedEvent");

            publisher.publishInventoryReserved(
                    new InventoryReservedEvent(event.getOrderId())
            );

            log.info("Published InventoryReservedEvent");

        } catch (IllegalArgumentException e) {

            publisher.publishInventoryFailed(
                    new InventoryFailedEvent(
                            event.getOrderId(),
                            InventoryFailureType.PRODUCT_NOT_FOUND,
                            null,
                            null
                    )
            );

        }
        catch (InsufficientStockException e)
        {
            publisher.publishInventoryFailed(
                    new InventoryFailedEvent(
                            event.getOrderId(),
                            InventoryFailureType.INSUFFICIENT_STOCK,
                            e.getRequestedQuantity(),
                            e.getAvailableQuantity()
                    )
            );
        }

        }
    }
