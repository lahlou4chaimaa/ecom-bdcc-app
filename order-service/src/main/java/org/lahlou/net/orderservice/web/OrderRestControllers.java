package org.lahlou.net.orderservice.web;

import org.lahlou.net.orderservice.entities.Order;
import org.lahlou.net.orderservice.repositories.OrderRepository;
import org.lahlou.net.orderservice.restclients.InventoryRestClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.antlr.v4.runtime.tree.xpath.XPath.findAll;

@RestController
@RequestMapping("/api")
public class OrderRestControllers
{
    private OrderRepository orderRepository;
    private InventoryRestClient inventoryRestClient;

    public OrderRestControllers(OrderRepository orderRepository ,  InventoryRestClient inventoryRestClient) {
        this.orderRepository = orderRepository;
        this.inventoryRestClient = inventoryRestClient;
    }
    @GetMapping("/orders")
    public List <Order> findAllOrders()
    {
        List<Order> allOrders =orderRepository.findAll();
        return allOrders;
    }
    @GetMapping("/orders/{id}")
    public Order finOrderById(@PathVariable String id)
    {
        Order order = orderRepository.findById(id).get();
         order.getProductItems().forEach(pi -> {
             pi.setProduct(inventoryRestClient.findProductById(pi.getProductId()));
         });
         return order;
    }
}
