package com.vk.PetHub.dto;

import java.time.LocalDateTime;

public record AdminUserResponse(
        Long id,        // Included so the client knows the generated ID
        String name,
        String email,
        String role,
        LocalDateTime createdAt
) {
}
