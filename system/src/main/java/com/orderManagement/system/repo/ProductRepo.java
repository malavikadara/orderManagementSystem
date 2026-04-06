package com.orderManagement.system.repo;

import com.orderManagement.system.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Long> {
}
