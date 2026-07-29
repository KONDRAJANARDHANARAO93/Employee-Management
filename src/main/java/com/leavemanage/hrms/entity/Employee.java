package com.leavemanage.hrms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Table(name="employees")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(nullable = false,unique = true,name="employee_code")
    private String employeeCode;

    @Column(nullable = false)
    private String firstName;


    @Column(nullable = false)
    private String lastName;


    @Column(nullable = false)
    private String designation;

    @Column(nullable = false)
    private Double salary;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime joiningDate;

    @NotNull
    @Column(nullable = false)
    private String phoneNumber;
    private String address;

@Column(nullable = false)
    private int availableLeaves=20;

    @Column(nullable = false)
    private boolean isActive=true;

    @ManyToOne(optional = false)
    @JoinColumn(name = "department_id")
    private Department department;


    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Employee manager;
    @OneToOne(optional = false)
    private User user;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    @PreUpdate
    public void updatedOn(){
        this.updatedAt=LocalDateTime.now();
    }
    @PrePersist
    public void createdOn(){
        this.updatedAt=LocalDateTime.now();
        this.createdAt=LocalDateTime.now();
    }

}
