package com.gedespace.gedemvc.services.impl;

import com.gedespace.gedemvc.entity.Product;
import com.gedespace.gedemvc.repository.ProductRepository;
import com.gedespace.gedemvc.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepository productRepository;
    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProduct(){
        return  productRepository.findAll();
    }

    public void deleteAllProducts(){
        productRepository.deleteAll();
    }


}
