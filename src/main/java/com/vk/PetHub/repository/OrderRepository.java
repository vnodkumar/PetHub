package com.vk.PetHub.repository;

import com.vk.PetHub.model.Order;
import com.vk.PetHub.model.User;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findAllByUserOrderByOrderDateDesc(User user);

    @EntityGraph(attributePaths = "user")
    List<Order> findAllByPaymentStatusAndOrderStatus(
            Order.PaymentStatus paymentStatus, Order.OrderStatus orderStatus, Sort sort
    );

    @EntityGraph(attributePaths = "user")
    List<Order> findAllByPaymentStatus(Order.PaymentStatus paymentStatus, Sort sort);

    @EntityGraph(attributePaths = "user")
    List<Order> findAllByOrderStatus(Order.OrderStatus OrderStatus, Sort sort);

    @EntityGraph(attributePaths = "user")
    List<Order> findAll(Sort sort);
}
