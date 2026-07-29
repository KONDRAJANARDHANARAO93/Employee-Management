package com.leavemanage.hrms.dto;

import com.leavemanage.hrms.enums.Role;
import lombok.Data;

@Data
public class LoginResponse {
    private String employeeCode;
    private String token;
    private String employeeName;
    private String message;
    private String companyEmail;
    private Role role;



}
