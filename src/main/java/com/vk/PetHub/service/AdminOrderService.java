package com.vk.PetHub.service;

import com.vk.PetHub.dto.AdminOrderResponse;
import com.vk.PetHub.model.Order;
import com.vk.PetHub.repository.OrderRepository;
import com.vk.PetHub.util.EnumParser;
import com.vk.PetHub.util.SortMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminOrderService {

    private final OrderRepository orderRepo;

    public AdminOrderService(OrderRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    @Transactional(readOnly = true)
    public List<AdminOrderResponse> getOrders(
            String sortField,
            String sortDir,
            String paymentStatus,
            String orderStatus
    ) {
        Order.PaymentStatus parsedPaymentStatus = EnumParser.parsePaymentStatus(paymentStatus);
        Order.OrderStatus parsedOrderStatus = EnumParser.parseOrderStatus(orderStatus);
        Sort sort = SortMapper.resolveOrderSort(sortField, sortDir);

        List<Order> orders = fetchFilteredOrders(parsedPaymentStatus, parsedOrderStatus, sort);

        return orders.stream()
                .map(order -> new AdminOrderResponse(
                        order.getId(),
                        order.getUser().getName(),
                        order.getOrderDate(),
                        order.getTotalAmount(),
                        order.getOrderStatus(),
                        order.getPaymentStatus()
                ))
                .toList();
    }

    private List<Order> fetchFilteredOrders(
            Order.PaymentStatus paymentStatus,
            Order.OrderStatus orderStatus,
            Sort sort
    ) {
        if (paymentStatus != null && orderStatus != null) {
            return orderRepo.findAllByPaymentStatusAndOrderStatus(paymentStatus, orderStatus, sort);
        }
        if (paymentStatus != null) {
            return orderRepo.findAllByPaymentStatus(paymentStatus, sort);
        }
        if (orderStatus != null) {
            return orderRepo.findAllByOrderStatus(orderStatus, sort);
        }
        return orderRepo.findAll(sort);
    }


}