package com.ecommerce.inventory.service.strategy;

import java.util.List;

import com.ecommerce.inventory.entity.InventoryBatch;

public interface InventoryStrategy {
    List<InventoryBatch> 
    getBatches(Long productId);
    
}