package com.vk.PetHub.service;

import com.vk.PetHub.dto.AdminUserResponse;
import com.vk.PetHub.model.User;
import com.vk.PetHub.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminUserService {

    private final UserRepository userRepo;

    AdminUserService(UserRepository userRepo){
        this.userRepo = userRepo;
    }

    public List<AdminUserResponse> getUsers(){
        List<AdminUserResponse> response = new ArrayList<>();
        List<User> users = userRepo.findAll();

        for(User user:users){
            response.add(
                    new AdminUserResponse(
                            user.getId(),
                            user.getName(),
                            user.getEmail(),
                            user.getRole().name(),
                            user.getCreatedAt()
                    )
            );
        }
        return response;
    }
}
