package com.liseup.userservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.liseup.userservice.dto.request.LpChangeRequest;
import com.liseup.userservice.dto.request.RegisterRequest;
import com.liseup.userservice.dto.response.ContactInfoResponse;
import com.liseup.userservice.dto.response.UserResponse;
import com.liseup.userservice.dto.response.UserSummaryResponse;
import com.liseup.userservice.service.StudentService;
import com.liseup.userservice.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/internal/user")
public class InternalController {

    private final UserService userService;

    private final StudentService studentService;
    
    //############### USER SERVICE ISTEKLERI ##################

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest request) {
        UserResponse response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/get-ids")
    public ResponseEntity<List<UserSummaryResponse>> findSummariesByIds(@RequestBody List<String> userIds) {
        return ResponseEntity.ok(userService.findSummariesByIds(userIds));
    }


    @GetMapping("/{userId}/contact-info")
    public ResponseEntity<ContactInfoResponse> getUserContactInfo(@PathVariable String userId) {
        return ResponseEntity.ok(userService.getUserContactInfo(userId));
    }

    //################## STUDENT SERVICE ISTEKLERI ###################

    @GetMapping("/{userId}/lp-balance")
    public ResponseEntity<Integer> getLpBalance(@PathVariable String userId) {
        return ResponseEntity.ok(studentService.getLpBalance(userId));
    }
    
    @PostMapping("/{userId}/lp-change")
    public ResponseEntity<?> updateLpBalance(@PathVariable String userId, @RequestBody LpChangeRequest request) {
        return ResponseEntity.ok(studentService.updateLpBalance(userId, request));
    }
    
    
}

