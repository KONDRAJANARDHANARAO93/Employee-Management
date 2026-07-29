package com.leavemanage.hrms.service;

import com.leavemanage.hrms.dto.CreateEmployeeRequest;
import com.leavemanage.hrms.dto.CreateEmployeeResponse;
import com.leavemanage.hrms.entity.Department;
import com.leavemanage.hrms.entity.Employee;
import com.leavemanage.hrms.entity.User;
import com.leavemanage.hrms.enums.Role;
import com.leavemanage.hrms.repository.DepartmentRepository;
import com.leavemanage.hrms.repository.EmployeeRepository;
import com.leavemanage.hrms.repository.UserRepository;
import com.leavemanage.hrms.util.PasswordGenerator;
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
    public CreateEmployeeResponse createEmployee(CreateEmployeeRequest request)
    {
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));
       // Department department=departmentRepository.findById(request.getDepartmentId()).orElseThrow(()-> new RuntimeException("Department not found"));
        Employee manager = null;

        if (request.getRole() == Role.EMPLOYEE)
        {
            if (request.getManagerId() == null)
            {
                throw new RuntimeException("Manager id is required");
            }
            manager= employeeRepository.findById(request.getManagerId()).orElseThrow(()->new RuntimeException("Manager is found"));

           if (manager.getUser().getRole() != Role.MANAGER)
           {
               throw new RuntimeException("Selected Employee is not a manager");
           }


        }
        if (userRepository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exists");
        }
        String temporaryPassword = PasswordGenerator.generateTemporaryPassword();
        String encodedPassword= passwordEncoder.encode(temporaryPassword);
        User user=new User();
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);
        user.setRole(request.getRole());
        User savedUser=userRepository.save(user);

        Employee employee=new Employee();
        employee.setUser(savedUser);
        employee.setDepartment(department);
        employee.setManager(manager);
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setSalary(request.getSalary());
        employee.setAddress(request.getAddress());
        employee.setDesignation(request.getDesignation());
        Employee savedEmp=employeeRepository.save(employee);
        String employeeCode = String.format("EMP%05d", savedEmp.getId());


        savedEmp.setEmployeeCode(employeeCode);

        savedEmp = employeeRepository.save(savedEmp);

        CreateEmployeeResponse response=new CreateEmployeeResponse();
        response.setEmployeeCode(savedEmp.getEmployeeCode());
        response.setTemporaryPassword(temporaryPassword);
        response.setCompanyEmail(savedUser.getEmail());
        response.setEmployeeId(savedEmp.getId());
        response.setEmployeeName(
                savedEmp.getFirstName() + " " + savedEmp.getLastName()
        );
        response.setMessage("Employee Created Successfully");



        return response;
    }
}

