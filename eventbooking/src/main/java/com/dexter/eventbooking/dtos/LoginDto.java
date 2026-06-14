package com.dexter.eventbooking.dtos;

import lombok.Data;

@Data
public class LoginDto {
    private String email;
    private String password;
}