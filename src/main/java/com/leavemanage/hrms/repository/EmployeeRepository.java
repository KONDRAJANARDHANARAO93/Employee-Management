package com.leavemanage.hrms.repository;

import com.leavemanage.hrms.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    Optional<Employee> findByEmployeeCode(String employeeCode);
    Optional<Employee> findByDepartmentId(Long departmentId);
    Optional<Employee> findByManagerId(Long managerId);

}
