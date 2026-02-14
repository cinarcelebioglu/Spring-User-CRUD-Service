package com.liseup.userservice.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorMessage {

  private MessageType messageType;
  private String details;

  public String prepareErrorMessage() {
    StringBuilder builder = new StringBuilder();
    builder.append("Code: ").append(this.messageType.getCode());
    builder.append(", Message: ").append(this.messageType.getMessage());
    if (this.details != null && !this.details.isEmpty()) {
      builder.append(", Details: ").append(this.details);
    }
    return builder.toString();
  }
}
