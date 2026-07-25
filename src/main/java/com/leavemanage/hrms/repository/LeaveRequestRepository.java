package com.leavemanage.hrms.repository;

import com.leavemanage.hrms.entity.LeaveRequest;
import com.leavemanage.hrms.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest,Long> {
    Optional<LeaveRequest> findByEmployeeId(Long employeeId);
    Optional<LeaveRequest> findByStatus(LeaveStatus status);
    Optional<LeaveRequest> findByEmployeeIdAndStatus(Long employeeId, LeaveStatus status);
}
