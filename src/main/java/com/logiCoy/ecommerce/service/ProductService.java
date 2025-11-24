package com.logiCoy.ecommerce.service;

import com.logiCoy.ecommerce.entity.Product;
import java.util.List;

public interface ProductService {
    List<Product> list();
    Product create(Product p);
    Product get(Long id);
}
