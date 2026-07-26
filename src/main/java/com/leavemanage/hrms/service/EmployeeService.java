package com.leavemanage.hrms.service;

import com.leavemanage.hrms.dto.CreateEmployeeRequest;
import com.leavemanage.hrms.dto.CreateEmployeeResponse;


public interface EmployeeService {

        CreateEmployeeResponse createEmployee(CreateEmployeeRequest request);

    }
