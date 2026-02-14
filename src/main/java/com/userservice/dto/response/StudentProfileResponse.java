package com.liseup.userservice.dto.response;

import java.time.LocalDate;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StudentProfileResponse {
    // User Tablosundan Gelenler
    private String email;
    private String firstName;
    private String lastName;
    private String avatarUrl;
    private String phoneNumber;

    // Student Tablosundan Gelenler
    private String parentEmail;
    private String schoolName;
    private Integer gradeLevel;
    private Integer gameLevel;
    private Integer xp;
    private Integer dailyStreak;
    private Integer lpBalance;
    private Integer nextLevelXp;
    private LocalDate registerDate;
    // private Integer projectCount; ???????
}