package com.vk.PetHub.controller;

import com.vk.PetHub.dto.AdminOrderResponse;
import com.vk.PetHub.service.AdminOrderService;
import org.springframework.data.domain.Page;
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
    //can apply filter to paymentStatus and orderStatus
    @GetMapping("/orders")
    public ResponseEntity<Page<AdminOrderResponse>> getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false) String sortDir,
            @RequestParam(required = false) String paymentStatus,
            @RequestParam(required = false) String orderStatus
    ){
        Page<AdminOrderResponse> response = orderService.getOrders(page,size,sortField,sortDir,paymentStatus,orderStatus);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
