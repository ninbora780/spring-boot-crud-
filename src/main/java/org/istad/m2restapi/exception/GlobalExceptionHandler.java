package org.istad.m2restapi.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler (ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e){

        ErrorResponse<?> response = ErrorResponse.builder()
                .message("Business logic error , please check.")
                .status(e.getStatusCode().value())
                .details(e.getReason())
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(e.getStatusCode())
                .body(response);
    }
}
