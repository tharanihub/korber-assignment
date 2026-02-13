package com.ecommerce.order;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.ecommerce.order.dto.*;
import com.ecommerce.order.entity.ProductOrder;
import com.ecommerce.order.repository.OrderRepository;
import com.ecommerce.order.service.OrderService;


import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class OrderApplicationTests {

	@Test
	void contextLoads() {
	}
	@Mock
    private RestTemplate restTemplate;

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldPlaceOrderSuccessfully() {

        // 1️⃣ Mock Request
        OrderRequest request = new OrderRequest();
        request.setProductId(1002L);
        request.setQuantity(3);

        // 2️⃣ Mock Inventory Response
        InventoryBatchDTO batch = new InventoryBatchDTO();
        batch.setBatchId(1L);
        batch.setQuantity(5);

        InventoryBatchDTO[] batches = { batch };

        Mockito.when(restTemplate.getForObject(
                Mockito.anyString(),
                Mockito.eq(InventoryBatchDTO[].class)))
                .thenReturn(batches);

        // 3️⃣ Mock Repository Save
        ProductOrder savedOrder = new ProductOrder();
        savedOrder.setOrderId(5012L);
        savedOrder.setProductId(1002L);
        savedOrder.setQuantity(3);
        savedOrder.setStatus("PLACED");
        savedOrder.setOrderDate(LocalDate.now());

        Mockito.when(repository.save(Mockito.any(ProductOrder.class)))
                .thenReturn(savedOrder);

        // 4️⃣ Call Service
        OrderResponse response = orderService.placeOrder(request);

        // 5️⃣ Assertions
        assertEquals("PLACED", response.getStatus());
        assertEquals(1002L, response.getProductId());
        assertEquals(1, response.getReservedFromBatchIds().size());
    }
}
