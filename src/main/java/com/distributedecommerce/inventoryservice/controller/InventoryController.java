package com.distributedecommerce.inventoryservice.controller;

import com.distributedecommerce.inventoryservice.dtos.CreateInventoryRequest;
import com.distributedecommerce.inventoryservice.dtos.ReserveInventoryRequest;
import com.distributedecommerce.inventoryservice.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UUID createInventory(
            @RequestBody CreateInventoryRequest request) {

        return service.createInventory(request);
    }

    @PostMapping("/reserve")
    @ResponseStatus(HttpStatus.OK)
    public void reserveInventory(
            @RequestBody ReserveInventoryRequest request) {

        service.reserveInventory(request);
    }
}
