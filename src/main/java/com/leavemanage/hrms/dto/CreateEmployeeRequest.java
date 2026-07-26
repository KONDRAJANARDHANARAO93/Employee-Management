package com.leavemanage.hrms.dto;

import com.leavemanage.hrms.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateEmployeeRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String designation;

    @NotNull
    private Double salary;

    @NotNull
    private LocalDate joiningDate;

    @NotBlank
    private String phoneNumber;
     @NotBlank
    private String address;

    @NotNull
    private Long departmentId;

    private Long managerId;

    @NotNull
    private Role role;
}