package com.ecommerce.inventory;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;


import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import com.ecommerce.inventory.entity.InventoryBatch;
import com.ecommerce.inventory.repository.InventoryRepository;
import com.ecommerce.inventory.service.InventoryService;
import com.ecommerce.inventory.service.strategy.InventoryStrategy;
import com.ecommerce.inventory.service.strategy.InventoryStrategyFactory;



@SpringBootTest
class InventoryApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("Test running successfully");
    }
    

	    @Mock
	    private InventoryRepository inventoryRepository;

	    @Mock
	    private InventoryStrategyFactory factory;

	    @Mock
	    private InventoryStrategy strategy;

	    @InjectMocks
	    private InventoryService inventoryService;


	    @Test
	    void shouldReturnBatchesUsingStrategy() {

	        Long productId = 1001L;

	        InventoryBatch batch = new InventoryBatch();
	        batch.setBatchId(1L);
	        batch.setQuantity(50);

	        Mockito.when(factory.getStrategy("EXPIRY"))
	                .thenReturn(strategy);

	        Mockito.when(strategy.getBatches(productId))
	                .thenReturn(List.of(batch));

	        List<InventoryBatch> result =
	                inventoryService.getInventory(productId);

	        assertEquals(1, result.size());
	        assertEquals(50, result.get(0).getQuantity());
	    }
	  
	    

}