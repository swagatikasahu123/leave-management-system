package com.swagatika.leavemanagement.service;

import com.swagatika.leavemanagement.model.LeaveRequest;
import com.swagatika.leavemanagement.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;

    // Constructor Injection (BEST PRACTICE)
    public LeaveService(LeaveRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    // Apply Leave (SAVE to DB)
    public LeaveRequest applyLeave(LeaveRequest leave) {
        leave.setStatus("PENDING");
        return leaveRepository.save(leave);
    }

    // Get all leaves (FETCH from DB)
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // Approve leave
    public LeaveRequest approveLeave(Long id) {
        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("APPROVED");
        return leaveRepository.save(leave);
    }

    // Reject leave
    public LeaveRequest rejectLeave(Long id) {
        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus("REJECTED");
        return leaveRepository.save(leave);
    }
}
