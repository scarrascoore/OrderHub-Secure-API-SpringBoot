package com.portfolio.orderhub.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "The email is required")
        @Email(message = "The email must be valid")
        String email,

        @NotBlank(message = "The password is required")
        String password
) {
}