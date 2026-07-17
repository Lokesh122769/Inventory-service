package com.distributedecommerce.inventoryservice.entity;


import com.distributedecommerce.inventoryservice.CustomExceptions.InsufficientStockException;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "inventory")
@EntityListeners(AuditingEntityListener.class)
public class Inventory {

    @Id
    @Column(nullable = false, updatable = false)
    @Getter
    private UUID id;

    @Column(nullable = false, unique = true)
    @Getter
    private UUID productId;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Integer availableQuantity;

    @Column(nullable = false)
    private Integer reservedQuantity;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Inventory() {
    }

    public static Inventory create(
            UUID productId,
            String productName,
            Integer quantity) {

        Objects.requireNonNull(productId);
        Objects.requireNonNull(productName);
        Objects.requireNonNull(quantity);

        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity must be positive.");

        Inventory inventory = new Inventory();

        inventory.id = UUID.randomUUID();
        inventory.productId = productId;
        inventory.productName = productName;
        inventory.availableQuantity = quantity;
        inventory.reservedQuantity = 0;
        inventory.createdAt=LocalDateTime.now();
        inventory.updatedAt=LocalDateTime.now();

        return inventory;
    }

    public void reserve(Integer quantity) {

        validateQuantity(quantity);

        if (availableQuantity < quantity) {
            throw new InsufficientStockException(
                    productId,
                    quantity,
                    availableQuantity
            );
        }

        availableQuantity -= quantity;
        reservedQuantity += quantity;
        updatedAt=  LocalDateTime.now();
    }

    public void release(Integer quantity) {

        validateQuantity(quantity);

        if (reservedQuantity < quantity) {
            throw new IllegalStateException("Reserved quantity is insufficient.");
        }

        reservedQuantity -= quantity;
        availableQuantity += quantity;
        updatedAt=LocalDateTime.now();
    }

    public void confirmReservation(Integer quantity) {

        validateQuantity(quantity);

        if (reservedQuantity < quantity) {
            throw new IllegalStateException("Reserved quantity is insufficient.");
        }

        reservedQuantity -= quantity;
        updatedAt=LocalDateTime.now();
    }

    public void addStock(Integer quantity) {

        validateQuantity(quantity);

        availableQuantity += quantity;

       updatedAt=LocalDateTime.now();
    }

    private void validateQuantity(Integer quantity) {

        Objects.requireNonNull(quantity);

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
    }


}