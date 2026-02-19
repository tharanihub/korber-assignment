package com.ecommerce.inventory.service.strategy;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.inventory.entity.InventoryBatch;
import com.ecommerce.inventory.repository.InventoryRepository;
@Service
public class ExpiryBasedStrategy implements InventoryStrategy {

    @Autowired
    private InventoryRepository repository;

    @Override
    public List<InventoryBatch> 
    getBatches(Long productId) {
        return repository
              .findByProductIdOrderByExpiryDateAsc(productId);
    }
	
}
