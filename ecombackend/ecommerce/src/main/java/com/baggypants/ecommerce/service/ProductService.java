package com.baggypants.ecommerce.service;

import com.baggypants.ecommerce.exception.ResourceNotFoundException;
import com.baggypants.ecommerce.model.Product;
import com.baggypants.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<Product> getAllProducts(Long categoryId, BigDecimal minPrice, BigDecimal maxPrice,
                                       String search, String sort, int page, int size) {
        Pageable pageable = createPageable(sort, page, size);
        return productRepository.findWithFilters(categoryId, minPrice, maxPrice, search, pageable);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public Product getProductBySlug(String slug) {
        return productRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with slug: " + slug));
    }

    public List<Product> getFeaturedProducts() {
        return productRepository.findByIsFeaturedTrueAndIsActiveTrue();
    }

    public List<Product> getNewArrivals() {
        return productRepository.findByIsNewTrueAndIsActiveTrueOrderByCreatedAtDesc();
    }

    private Pageable createPageable(String sort, int page, int size) {
        Sort sorting = switch (sort != null ? sort.toLowerCase() : "newest") {
            case "price_asc" -> Sort.by("price").ascending();
            case "price_desc" -> Sort.by("price").descending();
            case "popular" -> Sort.by("reviewCount").descending();
            case "rating" -> Sort.by("rating").descending();
            default -> Sort.by("createdAt").descending();
        };
        return PageRequest.of(page, size, sorting);
    }
}