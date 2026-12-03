package org.istad.m2restapi.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ErrorResponse<T> {
    String message;
    Integer status;
    LocalDateTime timeStamp;
    T details;

}
