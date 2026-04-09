package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ForgotPasswordRequest {
    private String email;

    @JsonProperty("newPassword")
    private String newPassword;
}
