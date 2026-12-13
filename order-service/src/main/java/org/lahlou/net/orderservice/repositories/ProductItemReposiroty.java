package org.lahlou.net.orderservice.repositories;

import org.lahlou.net.orderservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemReposiroty extends JpaRepository<ProductItem,Long> {
}
