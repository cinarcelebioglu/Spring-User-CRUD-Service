package com.liseup.userservice.handler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.liseup.userservice.exception.BaseException;
import com.liseup.userservice.exception.ErrorMessage;
import com.liseup.userservice.exception.MessageType;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<Object> handleBaseException(BaseException ex) {
        ErrorMessage errorObj = ex.getErrorMessage();
        MessageType type = errorObj.getMessageType();

        // JSON Hazırlama
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("timestamp", LocalDateTime.now());
        responseBody.put("code", type.getCode());       // Örn: ERR004
        responseBody.put("message", type.getMessage()); // Örn: Bakiye negatif olamaz
        responseBody.put("details", errorObj.getDetails()); // Varsa detay mesajı

        return new ResponseEntity<>(responseBody, HttpStatus.BAD_REQUEST);
    }

    // Beklenmedik diğer tüm hatalar için
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("timestamp", LocalDateTime.now());
        responseBody.put("code", MessageType.GENERAL_EXCEPTION.getCode());
        responseBody.put("message", MessageType.GENERAL_EXCEPTION.getMessage());
        responseBody.put("details", ex.getMessage());

        return new ResponseEntity<>(responseBody, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}