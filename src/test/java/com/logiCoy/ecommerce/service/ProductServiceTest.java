package com.logiCoy.ecommerce.service;

import com.logiCoy.ecommerce.entity.Product;
import com.logiCoy.ecommerce.repository.ProductRepository;
import com.logiCoy.ecommerce.service.impl.ProductServiceImpl;
import com.logiCoy.ecommerce.exception.NotFoundException;

import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for ProductService using Mockito.
 */
class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        productRepository = Mockito.mock(ProductRepository.class);
        productService = new ProductServiceImpl(productRepository);
    }

    @Test
    void listProducts_returnsAll() {
        // arrange
        Product p = new Product();
        p.setId(1L);
        p.setName("T-Shirt");
        when(productRepository.findAll()).thenReturn(List.of(p));

        // act
        List<Product> result = productService.list();

        // assert
        assertEquals(1, result.size());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void getProduct_notFound_throwsException() {
        // arrange
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        // act + assert
        NotFoundException ex = assertThrows(NotFoundException.class, () -> productService.get(1L));

        assertTrue(ex.getMessage().contains("Product Not Found"));
    }

    @Test
    void getProduct_success() {
        // arrange
        Product product = new Product();
        product.setId(1L);
        product.setName("Kurta");

        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        // act
        Product found = productService.get(1L);

        // assert
        assertNotNull(found);
        assertEquals("Kurta", found.getName());
        verify(productRepository, times(1)).findById(1L);
    }
}
