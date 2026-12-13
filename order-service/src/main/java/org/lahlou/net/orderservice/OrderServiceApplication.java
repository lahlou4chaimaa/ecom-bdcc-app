package org.lahlou.net.orderservice;

import org.lahlou.net.orderservice.entities.Order;
import org.lahlou.net.orderservice.entities.OrderState;
import org.lahlou.net.orderservice.entities.ProductItem;
import org.lahlou.net.orderservice.model.Product;
import org.lahlou.net.orderservice.repositories.OrderRepository;
import org.lahlou.net.orderservice.repositories.ProductItemReposiroty;
import org.lahlou.net.orderservice.restclients.InventoryRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(OrderServiceApplication.class, args);
    }

 @Bean
    CommandLineRunner commandLineRunner (
            OrderRepository orderRepository ,
            ProductItemReposiroty productItemReposiroty ,
            InventoryRestClient inventoryRestClient){
        return args -> {
            List<Product>allProducts = inventoryRestClient.getAllProducts();
            for (int i=0;i<5;i++){
                Order order = Order.builder()
                        .id(UUID.randomUUID().toString())
                        .date(LocalDate.now())
                        .state(OrderState.PENDING)
                        .build();
               Order savedOrder= orderRepository.save(order);

                allProducts.forEach(p -> {
                    ProductItem productItem = ProductItem.builder()
                            .productId(p.getId())
                            .quantity(p.getQuantity())
                            .price(p.getPrice())
                            .order(savedOrder)
                            .build();
                    productItemReposiroty.save(productItem);
                });
            }
        };
    }

}
