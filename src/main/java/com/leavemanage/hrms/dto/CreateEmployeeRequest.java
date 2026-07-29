package com.leavemanage.hrms.dto;

import com.leavemanage.hrms.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CreateEmployeeRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String designation;
    @NotBlank
    private String email;


    @NotNull
    private Double salary;

    @NotNull
    private LocalDateTime joiningDate;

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