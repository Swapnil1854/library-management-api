package com.library.library_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String token;      // JWT token returned after login/register
    private String name;       // user's name
    private String email;      // user's email
    private String role;       // USER or ADMIN
}