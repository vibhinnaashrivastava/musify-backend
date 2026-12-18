package com.musify.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private Boolean success;
    private String message;
    private String verificationToken;
    private String userEmail;
    private String role;

    public static AuthResponse success(String verificationToken, String userEmail, String role){
        return new AuthResponse(true, "Authentication Done", verificationToken, userEmail, role);
    }

    public static AuthResponse error(String message){
        return new AuthResponse(false, message, null, null, null);
    }
}
