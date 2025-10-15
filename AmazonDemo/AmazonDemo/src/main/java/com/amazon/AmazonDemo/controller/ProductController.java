package com.amazon.AmazonDemo.controller;

import com.amazon.AmazonDemo.model.Product;
import com.amazon.AmazonDemo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("/product")
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @PostMapping("/product")
    public String createProduct(@RequestBody Product product) {
        service.createProduct(product);
        return "created successfully";
    }
    @GetMapping("/{id}")
    public String getAllProductByID(@PathVariable int id) {
        return service.getAllProductById(id);
    }
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id,@RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }
}
