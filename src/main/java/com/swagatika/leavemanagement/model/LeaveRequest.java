package com.swagatika.leavemanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "leave_requests")
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Employee ID cannot be null")
    private Long employeeId;

    @NotBlank(message = "Reason cannot be empty")
    private String reason;

    private String status;

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for employeeId
    public Long getEmployeeId() {
        return employeeId;
    }

    // Setter for employeeId
    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    // Getter for reason
    public String getReason() {
        return reason;
    }

    // Setter for reason
    public void setReason(String reason) {
        this.reason = reason;
    }

    // Getter for status
    public String getStatus() {
        return status;
    }

    // Setter for status
    public void setStatus(String status) {
        this.status = status;
    }
}
