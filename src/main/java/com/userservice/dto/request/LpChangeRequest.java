package com.liseup.userservice.dto.request;

import com.liseup.userservice.enums.LpActivityType;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LpChangeRequest {
    
    @NotNull
    private Integer change; // Pozitif veya negatif olabilir
    
    private String description; // "Proje X Tamamlandı" veya "Market Alışverişi" gibi
    
    private String sourceService; // "PROJECT_SERVICE" veya "MARKETPLACE_SERVICE" olabilir

    private String referenceId;

    private LpActivityType activityType;
}
