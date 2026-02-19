package com.ecommerce.inventory.service.strategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InventoryStrategyFactory {

    @Autowired
    private ExpiryBasedStrategy expiryStrategy;

    public InventoryStrategy getStrategy(String type) {

        if ("EXPIRY".equalsIgnoreCase(type)) {
            return expiryStrategy;
        }

        throw new IllegalArgumentException("Invalid strategy");
        
    }
}