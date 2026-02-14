package com.liseup.userservice.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import com.liseup.userservice.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.liseup.userservice.dto.response.LpHistoryResponse;
import com.liseup.userservice.dto.response.StudentProfileResponse;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/me")
    public ResponseEntity<StudentProfileResponse> getMyProfile(@RequestHeader("x-user-id") String userId) {
        return ResponseEntity.ok(studentService.getProfile(userId));
    }

    @GetMapping("/me/lp-history")
    public ResponseEntity<List<LpHistoryResponse>> getLpHistory(@RequestHeader("x-user-id") String userId) {
        return ResponseEntity.ok(studentService.getLpHistory(userId));
    }
}
