package org.lahlou.net.inventoryservice;

import org.lahlou.net.inventoryservice.entities.Product;
import org.lahlou.net.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner init(ProductRepository productRepository) {
        return args ->
        {productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Computer").price(2300).quantity(5).build());
        productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("Printer").price(15000).quantity(10).build());
        productRepository.save(Product.builder().id(UUID.randomUUID().toString()).name("SmartPhone").price(6000).quantity(34).build());};
    }
}


