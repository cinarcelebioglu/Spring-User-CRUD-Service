package com.liseup.userservice.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @Email(message = "E-mail uygun degil.")
    @NotBlank(message = "E-mail bos olamaz.")
    private String email;

    @NotBlank(message = "Sifre bos olamaz.")
    private String password;
}