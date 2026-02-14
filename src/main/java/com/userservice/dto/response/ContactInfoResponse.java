package com.liseup.userservice.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ContactInfoResponse {
    private String email;
    private String phoneNumber; 
    private String parentEmail; 
}