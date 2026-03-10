package com.samir.documentprocessingservice.securityConfig;

import lombok.Getter;
import lombok.Setter;

@Getter
public class AuthRequest {

    private String username;
    @Setter
    private String password;


}