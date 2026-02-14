package com.liseup.userservice.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.liseup.userservice.dto.request.LpChangeRequest;
import com.liseup.userservice.dto.response.LpHistoryResponse;
import com.liseup.userservice.dto.response.StudentProfileResponse;
import com.liseup.userservice.exception.BaseException;
import com.liseup.userservice.exception.ErrorMessage;
import com.liseup.userservice.exception.MessageType;
import com.liseup.userservice.model.LpTransactionHistory;
import com.liseup.userservice.model.Student;
import com.liseup.userservice.model.User;
import com.liseup.userservice.repository.LpHistoryRepository;
import com.liseup.userservice.repository.StudentRepository;
import com.liseup.userservice.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final LpHistoryRepository lpHistoryRepository;

    private final UserRepository userRepository;

    @Transactional
    public Integer updateLpBalance(String userId, LpChangeRequest request) {

        Student student = studentRepository.findById(userId)
                .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND, "id: " + userId)));

        int currentBalance = student.getLpBalance();
        int change = request.getChange();

        // Yetersiz Bakiye Kontrolü
        if (change < 0 && (currentBalance + change < 0)) {
            throw new BaseException(new ErrorMessage(MessageType.BALANCE_NEGATIVE, "Mevcut bakiye: " + currentBalance +
                    ", Istenen: " + Math.abs(change)));
        }

        // Hesapla ve Güncelle
        int newBalance = currentBalance + change;
        student.setLpBalance(newBalance);
        studentRepository.save(student);

        // Loglama

        LpTransactionHistory history = new LpTransactionHistory();
        history.setUserId(userId);
        history.setAmount(change);
        history.setBalanceAfter(newBalance);
        history.setActivityType(request.getActivityType());

        if (request.getSourceService() != null) {
            history.setSourceService(request.getSourceService());
        }
        if (request.getReferenceId() != null) {
            history.setReferenceId(request.getReferenceId());
        }
        if (request.getDescription() != null) {
            history.setDescription(request.getDescription());
        }

        System.out.println(userId + " için LP güncellendi. Yeni bakiye: " + newBalance);

        lpHistoryRepository.save(history);

        return newBalance;
    }

    // Cacheable
    public Integer getLpBalance(String userId) {
        Student student = studentRepository.findById(userId)
                .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND, "id: " + userId)));
        return student.getLpBalance();
    }

    public StudentProfileResponse getProfile(String userId) {
        Optional<Student> studentOpt = Optional.ofNullable(studentRepository.findById(userId).orElse(null));
        // User Tablosundan Gelenler
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BaseException(new ErrorMessage(MessageType.USER_NOT_FOUND, "id: " + userId)));

        // Student Tablosundan Gelenler
        Student student = studentRepository.findById(userId).orElse(null);

        // Mapping
        return StudentProfileResponse.builder()
                // --- User Tablosundan Gelenler ---
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .avatarUrl(user.getAvatarUrl()) // Resim yoksa null gider, frontend baş harfi basar
                .phoneNumber(user.getPhoneNumber())
                .registerDate(user.getCreatedAt() != null ? user.getCreatedAt().toLocalDate() : LocalDate.now())

                // --- Student Tablosundan Gelenler ---
                .gameLevel(studentOpt.map(Student::getGameLevel).orElse(1))
                .xp(studentOpt.map(Student::getXp).orElse(0))
                .dailyStreak(studentOpt.map(Student::getDailyStreak).orElse(0))
                .lpBalance(studentOpt.map(Student::getLpBalance).orElse(0))
                .schoolName(studentOpt.map(Student::getSchoolName).orElse("Belirtilmemiş"))
                .nextLevelXp(studentOpt.map(Student::getNextLevelXp).orElse(1500))
                .parentEmail(student.getParentEmail())
                .schoolName(student.getSchoolName())
                .gradeLevel(student.getGradeLevel())
                .build();
    }

    public List<LpHistoryResponse> getLpHistory(String userId) {
        return lpHistoryRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(history -> LpHistoryResponse.builder()
                        .transactionId(history.getTransactionId())
                        .userId(history.getUserId())
                        .amount(history.getAmount())
                        .balanceAfter(history.getBalanceAfter())
                        .activityType(history.getActivityType())
                        .sourceService(history.getSourceService())
                        .referenceId(history.getReferenceId())
                        .description(history.getDescription())
                        .build())
                .collect(Collectors.toList());
    }
}
