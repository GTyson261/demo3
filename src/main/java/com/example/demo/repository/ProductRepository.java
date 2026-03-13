package com.example.demo.repository;

import com.example.demo.entinty.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {
    Optional<Product>findByName(String name);
    @Query(value = "SELECT * FROM product WHERE name = :name", nativeQuery = true)
    Product someCustomQuery(@Param("name") String name);
}
