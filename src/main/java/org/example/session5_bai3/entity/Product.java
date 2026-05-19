package org.example.session5_bai3.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products")

@Getter
@Setter
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Tên sản phẩm không được rỗng
    @NotBlank(message = "Name is required")
    private String name;

    // Giá phải lớn hơn 0
    @Min(value = 1, message = "Price must be greater than 0")
    private double price;
}
