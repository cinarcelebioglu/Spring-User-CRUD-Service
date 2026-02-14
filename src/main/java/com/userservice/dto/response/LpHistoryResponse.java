package com.liseup.userservice.dto.response;

import lombok.Builder;
import lombok.Data;
import com.liseup.userservice.enums.LpActivityType;

@Data
@Builder
public class LpHistoryResponse {
  private String transactionId;
  private String userId;
  private Integer amount;
  private Integer balanceAfter;
  private LpActivityType activityType;
  private String sourceService;
  private String referenceId;
  private String description;
}
