package com.codeOn.expenseTracker.dto;

import lombok.Data;

@Data
public class AuthDTO {
    public String email;
    public String password;
    public String token;

}
