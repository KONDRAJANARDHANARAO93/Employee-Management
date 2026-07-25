package com.leavemanage.hrms.entity;

import com.leavemanage.hrms.enums.LeaveStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name="leave_requests")
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    @Column(nullable = false,name = "from_date")
    private LocalDate fromDate;
    @NotNull
    @Column(nullable = false,name="to_date")
    private LocalDate toDate;
    @Column(nullable = false)
    @NotNull
    private String reason;
    private int numberOfDays;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeaveStatus status;
    @ManyToOne(optional = false)
    @JoinColumn(name="employee_id",nullable = false)
    private Employee employee;
    @Column(nullable = false,name="created_at")
    private LocalDateTime createdAt;
    @Column(nullable = false,name="updated_at")
    private LocalDateTime updatedAt;
    @PrePersist
    public void createdOn(){
        this.createdAt= LocalDateTime.now();
        this.updatedAt=LocalDateTime.now();
        if(this.status==null){
            this.status=LeaveStatus.PENDING_MANAGER;
        }
    }
    @PreUpdate
    public void updatedAt(){
        this.updatedAt=LocalDateTime.now();
    }

}
