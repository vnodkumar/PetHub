package com.vk.PetHub.controller;

import com.vk.PetHub.dto.AdminOrderResponse;
import com.vk.PetHub.service.AdminOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminOrderController {

    private final AdminOrderService orderService;

    public AdminOrderController(AdminOrderService orderService){
        this.orderService=orderService;
    }

    //returns orders sorted with optional sortField (default orderDate) in sortDir
    //can filter based on paymentStatus and orderStatus
    @GetMapping("/orders")
    public ResponseEntity<List<AdminOrderResponse>> getOrders(
            @RequestParam(required = false) String sortField, @RequestParam(required = false) String sortDir,
            @RequestParam(required = false) String paymentStatus, @RequestParam(required = false) String orderStatus){

        List<AdminOrderResponse> response = orderService.getOrders(sortField,sortDir,paymentStatus,orderStatus);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
