package org.lahlou.net.inventoryservice.web;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.lahlou.net.inventoryservice.entities.Product;
import org.lahlou.net.inventoryservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductRestController
{
    private ProductRepository productRepository;
    @Autowired
    public ProductRestController(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }
    @GetMapping("/products")
   // @PreAuthorize("hasAuthority('ADMIN')")
    public List<Product> productList()
    {
        return productRepository.findAll();
    }
    @GetMapping("/products/{id}")
   // @PreAuthorize("hasAuthority('USER')")
    public Product productById(@PathVariable String id)
    {
        return productRepository.findById(id).get();
    }

    public Authentication authentication (Authentication authentication)
    {
        return authentication;
    }
}
