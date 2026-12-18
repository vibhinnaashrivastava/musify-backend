package com.musify.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private String userId;
    private String userName;
    private String userEmail;
    private Role role;

    public enum Role{
        USER, ADMIN
    }
}
