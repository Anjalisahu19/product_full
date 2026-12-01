package com.example.product;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private ProductRepositary pr;

    public Product saveProduct(Product pro) {
        return pr.save(pro);
    }

    public List<Product> getAllProducts() {
        return pr.findAll();
    }
}
