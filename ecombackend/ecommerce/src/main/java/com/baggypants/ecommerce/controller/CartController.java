package com.baggypants.ecommerce.controller;

import com.baggypants.ecommerce.dto.ApiResponse;
import com.baggypants.ecommerce.model.Cart;
import com.baggypants.ecommerce.model.CartItem;
import com.baggypants.ecommerce.model.User;
import com.baggypants.ecommerce.service.CartService;
import com.baggypants.ecommerce.service.UserService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> getCart(Authentication authentication) {
        User user = userService.getCurrentUser(authentication.getName());
        Cart cart = cartService.getUserCart(user.getId());

        BigDecimal subtotal = cart.getItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.10));
        BigDecimal shipping = BigDecimal.valueOf(100.00);
        BigDecimal total = subtotal.add(tax).add(shipping);

        Map<String, Object> response = new HashMap<>();
        response.put("id", cart.getId());
        response.put("userId", cart.getUser().getId());
        response.put("items", cart.getItems());
        response.put("itemCount", cart.getItems().stream().mapToInt(CartItem::getQuantity).sum());
        response.put("subtotal", subtotal);
        response.put("tax", tax);
        response.put("shipping", shipping);
        response.put("total", total);
        response.put("updatedAt", cart.getUpdatedAt());

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/items")
    public ResponseEntity<ApiResponse<CartItem>> addToCart(
            @RequestBody AddToCartRequest request,
            Authentication authentication
    ) {
        User user = userService.getCurrentUser(authentication.getName());
        CartItem item = cartService.addToCart(
                user.getId(),
                request.getProductId(),
                request.getQuantity(),
                request.getSize(),
                request.getColor()
        );
        return ResponseEntity.ok(ApiResponse.success("Item added to cart successfully", item));
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<CartItem>> updateCartItem(
            @PathVariable Long itemId,
            @RequestBody UpdateCartItemRequest request
    ) {
        CartItem item = cartService.updateCartItem(
                itemId,
                request.getQuantity(),
                request.getSize(),
                request.getColor()
        );
        return ResponseEntity.ok(ApiResponse.success("Cart item updated successfully", item));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(@PathVariable Long itemId) {
        cartService.removeFromCart(itemId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart successfully", null));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> clearCart(Authentication authentication) {
        User user = userService.getCurrentUser(authentication.getName());
        cartService.clearCart(user.getId());
        return ResponseEntity.ok(ApiResponse.success("Cart cleared successfully", null));
    }

    @Data
    public static class AddToCartRequest {
        private Long productId;
        private Integer quantity;
        private String size;
        private String color;
    }

    @Data
    public static class UpdateCartItemRequest {
        private Integer quantity;
        private String size;
        private String color;
    }
}