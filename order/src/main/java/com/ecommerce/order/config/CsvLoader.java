package com.ecommerce.order.config;

import com.ecommerce.order.entity.ProductOrder;
import com.ecommerce.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;

@Component
public class CsvLoader implements CommandLineRunner {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public void run(String... args) throws Exception {
    	orderRepository.deleteAll();

        ClassPathResource resource = new ClassPathResource("data.csv");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            reader.lines().skip(1)
                  .map(line -> line.split(","))
                  .map(fields -> {
                      ProductOrder order = new ProductOrder();
                      order.setProductId(Long.parseLong(fields[1]));
                      order.setProductName(fields[2]);
                      order.setQuantity(Integer.parseInt(fields[3]));
                      order.setStatus(fields[4]);
                      order.setOrderDate(LocalDate.parse(fields[5]));
                      return order;
                  })
                  .forEach(orderRepository::save);
        }
        System.out.println("Order CSV loaded successfully!");
    }
}