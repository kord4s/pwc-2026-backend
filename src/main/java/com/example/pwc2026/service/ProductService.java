package com.example.pwc2026.service;

import com.example.pwc2026.model.Product;
import com.example.pwc2026.repository.ProductRepostiory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class ProductService {
    private final ProductRepostiory productRepostiory;

    public ProductService(ProductRepostiory productRepostiory){
        this.productRepostiory = productRepostiory;
    }

    public List<Product> getAllProducts() throws ExecutionException, InterruptedException{
        return productRepostiory.findAll();
    }

    public Product getProductById(String id) throws ExecutionException, InterruptedException {
        return productRepostiory.findById(id);
    }

    public void addOrUpdateProduct(Product product) throws ExecutionException, InterruptedException {
        productRepostiory.save(product);
    }

    public Boolean deleteProduct(String id) throws ExecutionException, InterruptedException {
        return productRepostiory.delete(id);
    }
}
