package org.example.geminidemo.exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;

public record ErrorResponse(
    LocalDateTime timestamp,
    HttpStatus status,
    int statusCode,
    String error,
    String message,
    String path
) {
    public static ErrorResponse from(HttpStatus status, String message, String path) {
        return new ErrorResponse(
            LocalDateTime.now(),
            status,
            status.value(),
            status.getReasonPhrase(),
            message,
            path
        );
    }
}
