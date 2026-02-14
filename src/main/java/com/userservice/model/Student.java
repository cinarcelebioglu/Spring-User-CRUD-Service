package com.liseup.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class Student {

    @Id
    private String id; // User ID ile aynı olacak

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId 
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false) 
    private String parentEmail;

    private String schoolName;
    private Integer gradeLevel;

    private Integer gameLevel = 1;

    private Integer xp = 0;

    private Integer dailyStreak = 0;

    private Integer nextLevelXp = 1500;

    @Column(name = "lp_balance", nullable = false)
    private Integer lpBalance = 0;

    //private Integer projectCount = 0; ????????

}   
