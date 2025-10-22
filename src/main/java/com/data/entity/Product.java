package com.data.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Entity
@Table(name = "products")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

     int id;

    @Column(name = "product_name", unique = true, nullable = false,
    columnDefinition = "VARCHAR(100)")
     String productName;

    @Column(name = "price", unique = false, nullable = false,
    columnDefinition = "DOUBLE")
     double price;

    @Column(name = "description", unique = false,nullable = true,
    columnDefinition = "VARCHAR")
     String description;

    @Column(name = "product_type", unique = false,nullable = false,
    columnDefinition = "VARCHAR")
     String productType;
}
