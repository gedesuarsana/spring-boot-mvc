package com.gedespace.gedemvc.services;

import com.gedespace.gedemvc.entity.Product;

import java.util.List;

public interface ProductService {
    public Product saveProduct(Product product);

    public List<Product> getAllProduct();

    public void deleteAllProducts();
}
