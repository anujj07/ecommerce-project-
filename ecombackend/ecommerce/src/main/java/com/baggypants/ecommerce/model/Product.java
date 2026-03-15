package com.baggypants.ecommerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
    
    @Column(nullable = false, length = 200)
    private String name;
    
    @Column(nullable = false, unique = true, length = 200)
    private String slug;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal salePrice;
    
    private String sizes;
    private String colors;
    private String material;
    
    @Column(columnDefinition = "TEXT")
    private String careInstructions;
    
    private Integer stock = 0;
    
    @Column(unique = true, length = 50)
    private String sku;
    
    private String imageUrl1;
    private String imageUrl2;
    private String imageUrl3;
    private String imageUrl4;
    private String imageUrl5;
    
    private Boolean isActive = true;
    private Boolean isFeatured = false;
    private Boolean isNew = false;
    
    @Column(precision = 2, scale = 1)
    private java.math.BigDecimal rating = java.math.BigDecimal.valueOf(0.0);
    
    private Integer reviewCount = 0;
    private String metaTitle;
    
    @Column(columnDefinition = "TEXT")
    private String metaDescription;
    
    private String metaKeywords;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}