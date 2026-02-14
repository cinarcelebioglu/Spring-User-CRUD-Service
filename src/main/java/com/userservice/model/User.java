package com.liseup.userservice.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.github.f4b6a3.ulid.UlidCreator;
import com.liseup.userservice.enums.Role;
import com.liseup.userservice.enums.UserStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @Column(columnDefinition = "CHAR(26)")
    private String id = UlidCreator.getUlid().toString();

    @CreationTimestamp 
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Email
    @Column(unique = true, nullable = false)
    private String email; 

    @Column(name = "email_verification_code")
    private String emailVerificationCode;

    @Column(name = "phone_number", unique = true, columnDefinition = "CHAR(10)", nullable = false)
    private String phoneNumber;

    @Email
    @Column(unique = true, name = "new_email")
    private String newEmail; 

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private Role role;

    @Enumerated(EnumType.ORDINAL)
    @Column(nullable = false)
    private UserStatus status;

    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    @Column(name = "bio", length = 500)
    private String bio;


}