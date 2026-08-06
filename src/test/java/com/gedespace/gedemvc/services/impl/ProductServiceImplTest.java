package com.gedespace.gedemvc.services.impl;

import com.gedespace.gedemvc.entity.Product;
import com.gedespace.gedemvc.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void saveProduct_delegatesToRepositoryAndReturnsSavedProduct() {
        Product product = Product.builder()
                .name("Chair")
                .description("Wooden chair")
                .category("Furniture")
                .price(100)
                .build();
        Product saved = Product.builder()
                .id(1L)
                .name("Chair")
                .description("Wooden chair")
                .category("Furniture")
                .price(100)
                .build();
        when(productRepository.save(product)).thenReturn(saved);

        Product result = productService.saveProduct(product);

        assertThat(result).isEqualTo(saved);
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void getAllProduct_returnsAllProductsFromRepository() {
        Product first = Product.builder().id(1L).name("Chair").price(100).build();
        Product second = Product.builder().id(2L).name("Table").price(200).build();
        when(productRepository.findAll()).thenReturn(List.of(first, second));

        List<Product> result = productService.getAllProduct();

        assertThat(result).containsExactly(first, second);
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void getAllProduct_returnsEmptyListWhenNoProductsExist() {
        when(productRepository.findAll()).thenReturn(List.of());

        List<Product> result = productService.getAllProduct();

        assertThat(result).isEmpty();
    }

    @Test
    void deleteAllProducts_delegatesToRepository() {
        productService.deleteAllProducts();

        verify(productRepository, times(1)).deleteAll();
    }
}