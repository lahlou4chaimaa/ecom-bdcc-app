package org.lahlou.net.inventoryservice.repository;

import org.lahlou.net.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String>
{

}
