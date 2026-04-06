package com.orderManagement.system.controller;


import com.orderManagement.system.entity.Product;
import com.orderManagement.system.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/create")
    public Product addProduct(@RequestBody Product product)
    {
        return productService.addProduct(product);
    }
    @PutMapping("/update/{id}/quantity")
    public Product updateProduct(@PathVariable Long id,@RequestParam int quantity)
    {
        return productService.updateQuantity(id,quantity);
    }
    @GetMapping("/allProducts")
    public List<Product> getAllProducts()
    {
        return productService.getAllProducts();
    }
}
