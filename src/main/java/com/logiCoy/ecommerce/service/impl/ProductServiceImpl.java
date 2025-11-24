package com.logiCoy.ecommerce.service.impl;

import com.logiCoy.ecommerce.entity.Product;
import com.logiCoy.ecommerce.exception.NotFoundException;
import com.logiCoy.ecommerce.repository.ProductRepository;
import com.logiCoy.ecommerce.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Product> list() {
        return repo.findAll();
    }

    @Override
    public Product create(Product p) {
        return repo.save(p);
    }

    @Override
    public Product get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Product Not Found"));
    }
}
