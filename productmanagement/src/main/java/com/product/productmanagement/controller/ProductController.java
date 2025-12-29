package com.product.productmanagement.controller;

import com.product.productmanagement.model.Product;
import com.product.productmanagement.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")   // 🔥 VERY IMPORTANT FOR UI
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return service.save(product);
    }

    // READ
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return service.update(id, product);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.delete(id);
    }
}
