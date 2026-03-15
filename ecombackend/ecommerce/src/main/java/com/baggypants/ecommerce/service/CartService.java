package com.baggypants.ecommerce.service;

import com.baggypants.ecommerce.exception.ResourceNotFoundException;
import com.baggypants.ecommerce.model.Cart;
import com.baggypants.ecommerce.model.CartItem;
import com.baggypants.ecommerce.model.Product;
import com.baggypants.ecommerce.repository.CartItemRepository;
import com.baggypants.ecommerce.repository.CartRepository;
import com.baggypants.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public Cart getUserCart(Long userId) {
        return cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user"));
    }

    @Transactional
    public CartItem addToCart(Long userId, Long productId, Integer quantity, String size, String color) {
        Cart cart = getUserCart(userId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Optional<CartItem> existingItem = cartItemRepository
                .findByCartIdAndProductIdAndSizeAndColor(cart.getId(), productId, size, color);

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            item.setUpdatedAt(LocalDateTime.now());
            return cartItemRepository.save(item);
        } else {
            BigDecimal price = product.getSalePrice() != null ? product.getSalePrice() : product.getPrice();
            
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .quantity(quantity)
                    .size(size)
                    .color(color)
                    .price(price)
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();
            
            return cartItemRepository.save(newItem);
        }
    }

    @Transactional
    public CartItem updateCartItem(Long itemId, Integer quantity, String size, String color) {
        CartItem item = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));

        item.setQuantity(quantity);
        item.setSize(size);
        item.setColor(color);
        item.setUpdatedAt(LocalDateTime.now());

        return cartItemRepository.save(item);
    }

    @Transactional
    public void removeFromCart(Long itemId) {
        cartItemRepository.deleteById(itemId);
    }

    @Transactional
    public void clearCart(Long userId) {
        Cart cart = getUserCart(userId);
        cartItemRepository.deleteByCartId(cart.getId());
    }
}