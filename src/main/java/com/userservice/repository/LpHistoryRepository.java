package com.liseup.userservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.liseup.userservice.model.LpTransactionHistory;

@Repository
public interface LpHistoryRepository extends JpaRepository<LpTransactionHistory, String> {
    // Kullanıcının geçmişini tarihe göre tersten getir
    List<LpTransactionHistory> findByUserIdOrderByCreatedAtDesc(String userId);
}
