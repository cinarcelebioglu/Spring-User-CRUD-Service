package com.liseup.userservice.exception;

import lombok.Getter;

@Getter
public enum MessageType {
  GENERAL_EXCEPTION("ERR001", "Genel hata olustu"),
  INVALID_CREDENTIALS("ERR002", "Kullanici adi veya sifre yanlis"),
  USER_NOT_FOUND("ERR003", "Kullanici bulunamadi"),
  BALANCE_NEGATIVE("ERR004", "Bakiye negatif olamaz");
  
  MessageType(String code, String message) {
    this.code = code;
    this.message = message;
  }

  private final String code;
  private final String message;
}
