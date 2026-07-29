package com.leavemanage.hrms.dto;

import lombok.Data;

@Data
public class CreateEmployeeResponse {
private Long employeeId;

    private String employeeCode;

    private String employeeName;

    private String companyEmail;

    private String temporaryPassword;

    private String message;
}