package com.vk.PetHub.dto;

import com.vk.PetHub.model.Order;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AdminOrderResponse(
        Long id,
        String userName,
        LocalDateTime orderDate,
        BigDecimal totalAmount,
        Order.OrderStatus orderStatus,
        Order.PaymentStatus paymentStatus
) {
}
