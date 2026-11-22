package com.vk.PetHub.controller;

import com.vk.PetHub.dto.AdminUserResponse;
import com.vk.PetHub.service.AdminUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {
    private final AdminUserService adminUserService;

    public AdminUserController(AdminUserService adminUserService){
        this.adminUserService = adminUserService;
    }
    @GetMapping("/users")
    public ResponseEntity<List<AdminUserResponse>> getUsers(){
        List<AdminUserResponse> responses =  adminUserService.getUsers();

        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

}
