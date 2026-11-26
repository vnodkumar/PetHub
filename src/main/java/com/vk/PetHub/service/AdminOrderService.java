package com.vk.PetHub.service;

import com.vk.PetHub.dto.AdminOrderResponse;
import com.vk.PetHub.model.Order;
import com.vk.PetHub.repository.OrderRepository;
import com.vk.PetHub.util.EnumParser;
import com.vk.PetHub.util.SortMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminOrderService {

    private final int MAX_SIZE=10;
    private final OrderRepository orderRepo;

    public AdminOrderService(OrderRepository orderRepo) {
        this.orderRepo = orderRepo;
    }

    @Transactional(readOnly = true)
    public Page<AdminOrderResponse> getOrders(
            int page,
            int size,
            String sortField,
            String sortDir,
            String paymentStatus,
            String orderStatus
    ) {
        Order.PaymentStatus parsedPaymentStatus = EnumParser.parsePaymentStatus(paymentStatus);
        Order.OrderStatus parsedOrderStatus = EnumParser.parseOrderStatus(orderStatus);
        Sort sort = SortMapper.resolveOrderSort(sortField, sortDir);

        size = Math.max(size,MAX_SIZE);

        Page<Order> orders = fetchFilteredOrders(page,size,parsedPaymentStatus, parsedOrderStatus, sort);

        return orders.map(order -> new AdminOrderResponse(
                        order.getId(),
                        order.getUser().getName(),
                        order.getOrderDate(),
                        order.getTotalAmount(),
                        order.getOrderStatus(),
                        order.getPaymentStatus()
                ));
    }

    private Page<Order> fetchFilteredOrders(
            int page,
            int size,
            Order.PaymentStatus paymentStatus,
            Order.OrderStatus orderStatus,
            Sort sort
    ) {
        Pageable pageable = PageRequest.of(page,size,sort);

        if (paymentStatus != null && orderStatus != null) {
            return orderRepo.findAllByPaymentStatusAndOrderStatus(paymentStatus, orderStatus, pageable);
        }
        if (paymentStatus != null) {
            return orderRepo.findAllByPaymentStatus(paymentStatus, pageable);
        }
        if (orderStatus != null) {
            return orderRepo.findAllByOrderStatus(orderStatus, pageable);
        }
        return orderRepo.findAll(pageable);

    }


}