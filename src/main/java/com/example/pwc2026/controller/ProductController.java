package com.example.pwc2026.controller;

import com.example.pwc2026.exception.ResourceNotFoundException;
import com.example.pwc2026.model.Product;
import com.example.pwc2026.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() throws ExecutionException, InterruptedException {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable String id) throws ExecutionException, InterruptedException {
        Product product = productService.getProductById(id);
        if(product == null){
            throw new ResourceNotFoundException("Product with id " + id + " not found");
        }
        return product;
    }

    @PostMapping
    public void addOrUpdateProduct(@RequestBody @Valid Product product) throws ExecutionException, InterruptedException {
        productService.addOrUpdateProduct(product);
    }

    @DeleteMapping("/{id}")
    public Boolean deleteProduct(@PathVariable String id) throws ExecutionException, InterruptedException {
        return productService.deleteProduct(id);
    }
}
