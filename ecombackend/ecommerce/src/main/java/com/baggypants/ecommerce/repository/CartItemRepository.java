package com.baggypants.ecommerce.repository;

import com.baggypants.ecommerce.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartIdAndProductIdAndSizeAndColor(
        Long cartId, Long productId, String size, String color
    );
    void deleteByCartId(Long cartId);
}