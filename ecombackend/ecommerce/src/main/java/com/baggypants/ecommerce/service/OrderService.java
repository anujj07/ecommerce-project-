package com.baggypants.ecommerce.service;

import com.baggypants.ecommerce.dto.OrderDTO;
import com.baggypants.ecommerce.exception.ResourceNotFoundException;
import com.baggypants.ecommerce.model.*;
import com.baggypants.ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartService cartService;
    private final UserRepository userRepository;

    @Transactional
    public Order createOrder(Long userId, OrderDTO.CreateOrderRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = cartService.getUserCart(userId);
        
        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        BigDecimal subtotal = cart.getItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.10));
        BigDecimal shippingFee = BigDecimal.valueOf(100.00);
        BigDecimal total = subtotal.add(tax).add(shippingFee);

        Order order = Order.builder()
                .orderNumber(generateOrderNumber())
                .user(user)
                .status("PENDING")
                .subtotal(subtotal)
                .tax(tax)
                .shippingFee(shippingFee)
                .total(total)
                .shippingFirstName(request.getShippingAddress().getFirstName())
                .shippingLastName(request.getShippingAddress().getLastName())
                .shippingEmail(request.getShippingAddress().getEmail())
                .shippingPhone(request.getShippingAddress().getPhone())
                .shippingAddressLine1(request.getShippingAddress().getAddressLine1())
                .shippingAddressLine2(request.getShippingAddress().getAddressLine2())
                .shippingCity(request.getShippingAddress().getCity())
                .shippingState(request.getShippingAddress().getState())
                .shippingPostalCode(request.getShippingAddress().getPostalCode())
                .shippingCountry(request.getShippingAddress().getCountry())
                .billingFirstName(request.getBillingAddress().getFirstName())
                .billingLastName(request.getBillingAddress().getLastName())
                .billingEmail(request.getBillingAddress().getEmail())
                .billingPhone(request.getBillingAddress().getPhone())
                .billingAddressLine1(request.getBillingAddress().getAddressLine1())
                .billingAddressLine2(request.getBillingAddress().getAddressLine2())
                .billingCity(request.getBillingAddress().getCity())
                .billingState(request.getBillingAddress().getState())
                .billingPostalCode(request.getBillingAddress().getPostalCode())
                .billingCountry(request.getBillingAddress().getCountry())
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus("PENDING")
                .notes(request.getNotes())
                .estimatedDelivery(LocalDate.now().plusDays(7))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .items(new ArrayList<>())
                .build();

        order = orderRepository.save(order);

        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(cartItem.getProduct())
                    .productName(cartItem.getProduct().getName())
                    .productImage(cartItem.getProduct().getImageUrl1())
                    .quantity(cartItem.getQuantity())
                    .size(cartItem.getSize())
                    .color(cartItem.getColor())
                    .price(cartItem.getPrice())
                    .subtotal(cartItem.getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity())))
                    .createdAt(LocalDateTime.now())
                    .build();
            
            order.getItems().add(orderItem);
            orderItemRepository.save(orderItem);
        }

        cartService.clearCart(userId);

        return order;
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    public Page<Order> getUserOrders(Long userId, String status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        
        if (status != null && !status.isEmpty()) {
            return orderRepository.findByUserIdAndStatus(userId, status, pageable);
        } else {
            return orderRepository.findByUserId(userId, pageable);
        }
    }

    private String generateOrderNumber() {
        return "BP-" + System.currentTimeMillis();
    }
}