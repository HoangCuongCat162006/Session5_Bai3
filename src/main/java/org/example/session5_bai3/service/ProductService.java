package org.example.session5_bai3.service;



import org.example.session5_bai3.entity.Product;
import org.example.session5_bai3.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Hàm lấy toàn bộ sản phẩm
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Hàm lấy sản phẩm theo id
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Hàm thêm sản phẩm
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
}