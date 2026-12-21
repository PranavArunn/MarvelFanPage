package com.example.marvelfan.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterForm{
    @NotBlank(message = "Username cannot be blank")
    @Size(min = 3 , max = 20, message = "Username must be 3 to 20 characters")
    private String username;
    @NotBlank(message = "password cannot be blank")
    @Size(min = 6, message = "password must be minimum 6 characters")
    private String password;
    @NotBlank(message = "confirm password cannot be blank")
    private String confirmPassword;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

}

