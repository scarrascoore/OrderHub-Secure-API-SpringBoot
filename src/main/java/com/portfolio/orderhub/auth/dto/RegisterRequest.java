package com.portfolio.orderhub.auth.dto;

import com.portfolio.orderhub.user.entity.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "The full name is required")
        @Size(max = 120, message = "The full name must have a maximum of 120 characters")
        String fullName,

        @NotBlank(message = "The email is required")
        @Email(message = "The email must be valid")
        @Size(max = 150, message = "The email must have a maximum of 150 characters")
        String email,

        @NotBlank(message = "The password is required")
        @Size(min = 6, max = 100, message = "The password must have between 6 and 100 characters")
        String password,

        @NotNull(message = "The role is required")
        UserRole role
) {
}