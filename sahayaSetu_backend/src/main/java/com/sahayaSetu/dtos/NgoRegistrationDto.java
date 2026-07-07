package com.sahayaSetu.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class NgoRegistrationDto {

    @NotBlank(message = "NGO Name is required")
    private String name;

    @NotBlank(message = "Darpan ID is required")
    private String darpanId;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Contact phone is required")
    private String contactPhone;

    private String addressLine1;
    private String city;
}
