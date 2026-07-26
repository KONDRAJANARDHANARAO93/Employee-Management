package com.leavemanage.hrms.service;

import com.leavemanage.hrms.dto.CreateEmployeeRequest;
import com.leavemanage.hrms.dto.CreateEmployeeResponse;
import com.leavemanage.hrms.repository.DepartmentRepository;
import com.leavemanage.hrms.repository.EmployeeRepository;
import com.leavemanage.hrms.repository.LeaveRequestRepository;
import com.leavemanage.hrms.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository,UserRepository userRepository, DepartmentRepository departmentRepository,PasswordEncoder passwordEncoder){
        this.employeeRepository=employeeRepository;
        this.userRepository=userRepository;
        this.departmentRepository=departmentRepository;
        this.passwordEncoder=passwordEncoder;


    }

    @Override
    public CreateEmployeeResponse createEmployee(CreateEmployeeRequest request) {
        return null;
    }
}
