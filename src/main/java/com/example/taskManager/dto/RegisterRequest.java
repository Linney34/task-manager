package com.example.taskManager.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class RegisterRequest {
    @NotBlank
    @Size(min = 3, max = 30, message = "Password must be 8–100 characters")
    private String username;


    @NotBlank
    @Size(min = 8, max = 100, message = "Password must be 8–100 characters")
    private String password;

    @Email(message = "Email must be valid")
    @Size(max = 100, message = "Email must be at most 100 characters")
    private String email;
}