package com.quizz.ibsu.controllers;


import com.quizz.ibsu.dto.ProductStats;
import com.quizz.ibsu.entities.Product;
import com.quizz.ibsu.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/all")
    public List<Product> getAll() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @GetMapping("/stats")
    public ResponseEntity<List<ProductStats>> getProductStats() {
        List<ProductStats> stats = productService.getStats();
        return ResponseEntity.ok(stats);
    }
}
