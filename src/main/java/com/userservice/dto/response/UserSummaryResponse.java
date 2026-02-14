package com.liseup.userservice.dto.response;

import com.liseup.userservice.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserSummaryResponse {
    private String id;   //ULID     
    private String firstName;
    private String lastName;
    private Role role;    
}
