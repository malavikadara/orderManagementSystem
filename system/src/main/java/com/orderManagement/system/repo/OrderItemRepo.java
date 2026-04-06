package com.orderManagement.system.repo;

import com.orderManagement.system.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepo extends JpaRepository<OrderItems,Long> {
}
