package com.orderManagement.system.repo;

import com.orderManagement.system.Enum.OrderStatus;
import com.orderManagement.system.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepo extends JpaRepository<Order,Long> {
    List<Order> findByStatus(OrderStatus status);
}
