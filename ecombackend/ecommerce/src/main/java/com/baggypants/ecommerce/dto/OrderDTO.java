package com.baggypants.ecommerce.dto;

import lombok.Data;

@Data
public class OrderDTO {

    @Data
    public static class CreateOrderRequest {
        private AddressDTO shippingAddress;
        private AddressDTO billingAddress;
        private String paymentMethod;
        private String notes;
    }

    @Data
    public static class AddressDTO {
        private String firstName;
        private String lastName;
        private String email;
        private String phone;
        private String addressLine1;
        private String addressLine2;
        private String city;
        private String state;
        private String postalCode;
        private String country;
    }
}