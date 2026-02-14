package com.liseup.userservice.model;

import java.time.LocalDateTime;

import com.github.f4b6a3.ulid.UlidCreator;
import com.liseup.userservice.enums.LpActivityType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "lp_transaction_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LpTransactionHistory {

    @Id
    @Column(columnDefinition = "CHAR(26)")
    private String transactionId = UlidCreator.getUlid().toString();

    @Column(nullable = false, columnDefinition = "CHAR(26)")
    private String userId; // Kullanıcı ID

    @Column(nullable = false)
    private Integer amount;

    @Column(nullable = false)
    private Integer balanceAfter; // İşlemden sonra bakiye

    @Enumerated(EnumType.STRING)
    private LpActivityType activityType;

    private String description; // "Market Alışverişi", "Proje Ödülü"

    private String sourceService; // "MARKETPLACE", "PROJECT"

    private String referenceId; // Karşı servisteki ID (Sipariş No, Proje No vs.)

    private LocalDateTime createdAt = LocalDateTime.now();
}