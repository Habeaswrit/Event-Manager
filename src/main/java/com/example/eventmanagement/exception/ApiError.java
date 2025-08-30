package com.example.eventmanagement.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.http.HttpStatus;

import java.time.OffsetDateTime;

public class ApiError {
  private HttpStatus status;

  @JsonFormat(shape = JsonFormat.Shape.STRING)
  private OffsetDateTime timestamp = OffsetDateTime.now();

  private String message;
  private String path;

  public ApiError(HttpStatus status, String message, String path) {
    this.status = status;
    this.message = message;
    this.path = path;
  }

  public HttpStatus getStatus() { return status; }
  public OffsetDateTime getTimestamp() { return timestamp; }
  public String getMessage() { return message; }
  public String getPath() { return path; }
}
