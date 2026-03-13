package com.example.demo.controller;

import com.example.demo.entinty.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {
    private ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
        //return List.of(new Product(1L,"tv","50,000"));

    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<?> searchProduct(@PathVariable Long id) {
        Optional<Product> product = productRepository.findById(id);
       /* if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }

        return ResponseEntity.notFound().build();*/
        return productRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PatchMapping("/products")
    public Product updateProduct(@RequestBody Product product){
        return productRepository.save(product);
    }
    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long id){
        productRepository.deleteById(id);
    }
    @GetMapping("/search-product")
    public ResponseEntity<?>searchByName(@RequestParam String name){
return productRepository.findByName(name).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
