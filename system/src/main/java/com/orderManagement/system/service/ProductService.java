package com.orderManagement.system.service;

import com.orderManagement.system.entity.Product;
import com.orderManagement.system.exception.ProductException;
import com.orderManagement.system.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProductService {
    private final ProductRepo productRepo;
    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }
    public Product addProduct(Product product) {

        if (product.getProductId() != null &&
                productRepo.existsById(product.getProductId())) {
            throw new ProductException("Product already exists");
        }

        return productRepo.save(product);
    }
    public Product updateQuantity(Long id,int quantity)
    {
        Product prod= productRepo.findById(id).
                orElseThrow(() -> new ProductException("Order id " + id + " not found"));
       prod.setQuantity(quantity);
       return prod;
    }
    public List<Product> getAllProducts()
    {
        return productRepo.findAll();
    }
}
