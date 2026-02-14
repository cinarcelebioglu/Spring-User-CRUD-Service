package com.liseup.userservice.dto.request;

import com.liseup.userservice.enums.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "E-mail bos olamaz.")
    @Email(message = "E-mail uygun degil.")
    private String email;

    @NotBlank(message = "Sifre bos olamaz.")
    private String password;

    @NotBlank(message = "Ad bos olamaz.")
    private String firstName;

    @NotBlank(message = "Soyad bos olamaz.")
    private String lastName;
    
    @NotBlank(message = "Rol bos olamaz.")
    private Role role;

    @NotBlank(message = "Telefon bos olamaz.")
    private String phoneNumber;
}
