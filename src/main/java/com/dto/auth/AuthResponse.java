package com.dto.auth;

public class AuthResponse {

private String token;
private String tipe = "Bearer";

public AuthResponse(String token) {
    this.token = token;
}

public String getToken() {
    return token;
}

public String getTipe() {
    return tipe;
}
}