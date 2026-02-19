package com.ecommerce.inventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.inventory.dto.InventoryUpdateRequest;
import com.ecommerce.inventory.entity.InventoryBatch;
import com.ecommerce.inventory.service.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService service;
    
    
    @PostMapping("/insert")
    public InventoryBatch addInventory(@RequestBody InventoryBatch inventory) {
        return service.saveInventory(inventory);
    }

    // ✅ Get All Inventory
    @GetMapping
    public List<InventoryBatch> getAllInventory() {
        return service.getAllInventory();
    }

    @GetMapping("/{productId}")
    public List<InventoryBatch> getInventory(
            @PathVariable Long productId) {

        return service.getInventory(productId);
    }
    
    @PostMapping("/update")
    public ResponseEntity<String> updateInventory(@RequestBody InventoryUpdateRequest request) {
    	service.reserveStock(request);

        return ResponseEntity.ok("Inventory Updated");
    }
}