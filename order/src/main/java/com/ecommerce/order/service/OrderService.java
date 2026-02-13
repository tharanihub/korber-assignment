package com.ecommerce.order.service;

import com.ecommerce.order.dto.*;
import com.ecommerce.order.entity.ProductOrder;
import com.ecommerce.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.*;

@Service
public class OrderService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private OrderRepository repository;

    public OrderResponse placeOrder(OrderRequest request) {

        // Call Inventory Service
        String url = "http://localhost:8081/inventory/"+request.getProductId();

        InventoryBatchDTO[] batches =
                restTemplate.getForObject(url, InventoryBatchDTO[].class);

        if (batches == null || batches.length == 0) {
            throw new RuntimeException("Product not available");
        }

        int requiredQty = request.getQuantity();
        List<Long> reservedBatchIds = new ArrayList<>();
        String productName = "";

        for (InventoryBatchDTO batch : batches) {

            if (requiredQty <= 0) break;

            if (batch.getQuantity() > 0) {
                reservedBatchIds.add(batch.getBatchId());
                requiredQty -= batch.getQuantity();
            }
        }

        if (requiredQty > 0) {
            throw new RuntimeException("Insufficient stock");
        }

        // Save Order
        ProductOrder order = new ProductOrder();
        order.setProductId(request.getProductId());
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        ProductOrder savedOrder = repository.save(order);

        return OrderResponse.builder()
                .orderId(savedOrder.getOrderId())
                .productId(savedOrder.getProductId())
                .productName(productName)
                .quantity(savedOrder.getQuantity())
                .status(savedOrder.getStatus())
                .reservedFromBatchIds(reservedBatchIds)
                .message("Order placed. Inventory reserved.")
                .build();
    }
}