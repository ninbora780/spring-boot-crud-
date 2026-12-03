package org.istad.m2restapi.dto;

import jakarta.persistence.Column;

public record UserRequest(
        String name,
        String gender,
        String email,
        String password
){
}
