package com.vk.PetHub.util;

import com.vk.PetHub.exception.InvalidRequestParameterException;
import com.vk.PetHub.model.Order;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class EnumParser {
    public static Order.PaymentStatus parsePaymentStatus(String rawStatus) {
        if (rawStatus == null || rawStatus.isBlank()) {
            return null;
        }
        try {
            return Order.PaymentStatus.valueOf(rawStatus.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new InvalidRequestParameterException("Invalid payment status: " + rawStatus);
        }
    }

    public static Order.OrderStatus parseOrderStatus(String rawStatus) {
        if (rawStatus == null || rawStatus.isBlank()) {
            return null;
        }
        try {
            return Order.OrderStatus.valueOf(rawStatus.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new InvalidRequestParameterException("Invalid order status: " + rawStatus);
        }
    }
}
