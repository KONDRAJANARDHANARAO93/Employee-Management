package com.leavemanage.hrms.repository;

import com.leavemanage.hrms.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    Optional<Employee> findByEmployeeCode(String employeeCode);
    Optional<Employee> findByDepartmentId(Long departmentId);
    Optional<Employee> findByManagerId(Long managerId);

}
