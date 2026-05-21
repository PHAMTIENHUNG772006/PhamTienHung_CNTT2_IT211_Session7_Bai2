package com.re.session7.service;

import com.re.session7.model.entity.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>();
    public Product addProduct(Product product) {
        products.add(product);
        return product;
    };
}

