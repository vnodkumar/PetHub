package com.vk.PetHub.repository;

import com.vk.PetHub.model.Order;
import com.vk.PetHub.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findAllByUserOrderByOrderDateDesc(User user);

    @EntityGraph(attributePaths = "user")
    Page<Order> findAllByPaymentStatusAndOrderStatus(
            Order.PaymentStatus paymentStatus, Order.OrderStatus orderStatus, Pageable pageable
    );

    @EntityGraph(attributePaths = "user")
    Page<Order> findAllByPaymentStatus(Order.PaymentStatus paymentStatus, Pageable pageable);

    @EntityGraph(attributePaths = "user")
    Page<Order> findAllByOrderStatus(Order.OrderStatus OrderStatus, Pageable pageable);

    @EntityGraph(attributePaths = "user")
    Page<Order> findAll(Pageable pageable);
}
