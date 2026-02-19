package com.ecommerce.inventory.config;

import com.ecommerce.inventory.entity.InventoryBatch;
import com.ecommerce.inventory.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.stream.Collectors;

@Component
public class CsvLoader implements CommandLineRunner {

    @Autowired
    private InventoryRepository inventoryRepository;
    
    @Override
    public void run(String... args) throws Exception {
    	inventoryRepository.deleteAll();
        ClassPathResource resource = new ClassPathResource("data.csv");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            reader.lines().skip(1) // skip header
                  .map(line -> line.split(","))
                  .map(fields -> {
                      InventoryBatch batch = new InventoryBatch();
                      batch.setProductId(Long.parseLong(fields[1]));
                      batch.setProductName(fields[2]);
                      batch.setQuantity(Integer.parseInt(fields[3]));
                      batch.setExpiryDate(LocalDate.parse(fields[4].trim()));                        return batch;
                  })
                  .forEach(inventoryRepository::save);
        }
        System.out.println("Inventory CSV loaded successfully!");
    }
}