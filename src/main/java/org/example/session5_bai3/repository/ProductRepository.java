package org.example.session5_bai3.repository;


import org.example.session5_bai3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}