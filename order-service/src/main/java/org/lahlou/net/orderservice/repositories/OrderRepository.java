package org.lahlou.net.orderservice.repositories;

import org.lahlou.net.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,String>
{

}
