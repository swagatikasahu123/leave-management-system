package com.swagatika.leavemanagement.controller;

import com.swagatika.leavemanagement.model.LeaveRequest;
import com.swagatika.leavemanagement.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    // Constructor Injection
    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // POST: Apply for leave (VALIDATION ENABLED)
    @PostMapping
    public LeaveRequest applyLeave(@Valid @RequestBody LeaveRequest leave) {
        return leaveService.applyLeave(leave);
    }

    // GET: View all leave requests
    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return leaveService.getAllLeaves();
    }

    // PUT: Approve leave
    @PutMapping("/{id}/approve")
    public LeaveRequest approveLeave(@PathVariable Long id) {
        return leaveService.approveLeave(id);
    }

    // PUT: Reject leave
    @PutMapping("/{id}/reject")
    public LeaveRequest rejectLeave(@PathVariable Long id) {
        return leaveService.rejectLeave(id);
    }
}
