package com.ecommerce.inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.inventory.dto.InventoryUpdateRequest;
import com.ecommerce.inventory.entity.InventoryBatch;
import com.ecommerce.inventory.repository.InventoryRepository;
import com.ecommerce.inventory.service.strategy.InventoryStrategy;
import com.ecommerce.inventory.service.strategy.InventoryStrategyFactory;

@Service
public class InventoryService {
	@Autowired
	private InventoryRepository inventoryRepository;
    @Autowired
    private InventoryStrategyFactory factory;

    public List<InventoryBatch> getInventory(Long productId) {

        InventoryStrategy strategy =
                factory.getStrategy("EXPIRY");

        return strategy.getBatches(productId);
    }
    

        @Autowired
        private InventoryRepository repository;

		public void reserveStock(InventoryUpdateRequest request) {

            List<InventoryBatch> batches =
                    repository.findByProductIdOrderByExpiryDateAsc(
                            request.getProductId());

            int requiredQty = request.getQuantity();

            for (InventoryBatch batch : batches) {

                if (requiredQty <= 0) break;

                int available = batch.getQuantity();

                if (available >= requiredQty) {
                    batch.setQuantity(available - requiredQty);
                    requiredQty = 0;
                } else {
                    requiredQty -= available;
                    batch.setQuantity(0);
                }

                repository.save(batch);
            }

            if (requiredQty > 0) {
                throw new RuntimeException("Insufficient stock");
            }
        }

		public InventoryBatch saveInventory(InventoryBatch inventory) {
			return inventoryRepository.save(inventory);
		}

		public List<InventoryBatch> getAllInventory() {
			// TODO Auto-generated method stub
			return inventoryRepository.findAll();
		}

			// TODO Auto-generated method stub
			
		
}