package com.quizz.ibsu.repositories;

import com.quizz.ibsu.dto.ProductStats;
import com.quizz.ibsu.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("SELECT NEW com.quizz.ibsu.dto.ProductStats(p.category, AVG(p.price)) " +
            "FROM Product p GROUP BY p.category")
    List<ProductStats> getAveragePriceByCategory();
}
