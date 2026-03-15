package com.baggypants.ecommerce.controller;

import com.baggypants.ecommerce.dto.ApiResponse;
import com.baggypants.ecommerce.dto.OrderDTO;
import com.baggypants.ecommerce.model.Order;
import com.baggypants.ecommerce.model.User;
import com.baggypants.ecommerce.service.OrderService;
import com.baggypants.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(
            @RequestBody OrderDTO.CreateOrderRequest request,
            Authentication authentication
    ) {
        User user = userService.getCurrentUser(authentication.getName());
        Order order = orderService.createOrder(user.getId(), request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order placed successfully", order));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> getUserOrders(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication authentication
    ) {
        User user = userService.getCurrentUser(authentication.getName());
        Page<Order> orderPage = orderService.getUserOrders(user.getId(), status, page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("orders", orderPage.getContent());
        
        Map<String, Object> pagination = new HashMap<>();
        pagination.put("currentPage", orderPage.getNumber());
        pagination.put("totalPages", orderPage.getTotalPages());
        pagination.put("totalItems", orderPage.getTotalElements());
        pagination.put("itemsPerPage", orderPage.getSize());
        response.put("pagination", pagination);

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<Order>> getOrderById(@PathVariable Long orderId) {
        Order order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(ApiResponse.success(order));
    }
}