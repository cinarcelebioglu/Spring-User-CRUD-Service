package com.liseup.userservice.dto.response;

import com.liseup.userservice.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor 
@NoArgsConstructor
public class LoginResponse {
    private String userId;
    private Role role;
    private boolean isAuthenticated;
}
