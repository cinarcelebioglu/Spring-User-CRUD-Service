package com.liseup.userservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.liseup.userservice.dto.request.RegisterRequest;
import com.liseup.userservice.dto.response.ContactInfoResponse;
import com.liseup.userservice.dto.response.UserResponse;
import com.liseup.userservice.dto.response.UserSummaryResponse;
import com.liseup.userservice.enums.Role;
import com.liseup.userservice.enums.UserStatus;
import com.liseup.userservice.exception.BaseException;
import com.liseup.userservice.exception.ErrorMessage;
import com.liseup.userservice.exception.MessageType;
import com.liseup.userservice.model.Student;
import com.liseup.userservice.model.User;
import com.liseup.userservice.repository.StudentRepository;
import com.liseup.userservice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {
  
  private final UserRepository userRepository;
  
  private final PasswordEncoder passwordEncoder;
  
  private final StudentRepository studentRepository;
  
  public UserResponse registerUser(RegisterRequest request) {
    // 1. DTO -> Entity
    User user = new User();
    user.setEmail(request.getEmail());
    user.setFirstName(request.getFirstName());
    user.setLastName(request.getLastName());
    user.setRole(request.getRole());
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    String cleanPhone = request.getPhoneNumber().replaceAll("[^0-9]", "");
    user.setPhoneNumber(cleanPhone);
    
    // Varsayılan
    user.setStatus(UserStatus.WAITING_EMAIL_APPROVAL);
    
    User savedUser = userRepository.save(user);
    
    // 3. Entity -> DTO
    return new UserResponse(
      savedUser.getId(),
      savedUser.getEmail(),
      savedUser.getFirstName(),
      savedUser.getLastName(),
      savedUser.getRole()
    );
  }

  public List<UserSummaryResponse> findSummariesByIds(List<String> userIds) {
    
    List<User> users = userRepository.findAllByIdIn(userIds).orElseThrow( () -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND,
      "ID'lerden en az birisi yanlis")));
      
      return users.stream()
      .map(u -> new UserSummaryResponse(
        u.getId(), 
        u.getFirstName(), 
        u.getLastName(), 
        u.getRole()
      ))
      .collect(Collectors.toList());
    }
    
    
    
    public ContactInfoResponse getUserContactInfo(String userId) {
      User user = userRepository.findById(userId)
      .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND, "id: " + userId)));
      
      String parentEmail = null;
      
      if (user.getRole() == Role.STUDENT) {
        Student student = studentRepository.findById(userId).orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND, "id: " + userId)));
        parentEmail = student.getParentEmail();
      }
      
      return new ContactInfoResponse(
        user.getEmail(),
        user.getPhoneNumber(),
        parentEmail // Öğrenci değilse null
      );
    }

    
  }
  