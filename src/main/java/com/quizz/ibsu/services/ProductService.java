package com.quizz.ibsu.services;

import com.quizz.ibsu.dto.ProductStats;
import com.quizz.ibsu.entities.Product;
import com.quizz.ibsu.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource not found"));
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public List<ProductStats> getStats() {
        return productRepository.getAveragePriceByCategory();
    }
}
