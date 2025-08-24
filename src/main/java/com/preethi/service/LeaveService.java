package com.preethi.service;

import com.preethi.model.Leave;
import com.preethi.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    // Get all leaves
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // Get leave by ID
    public Optional<Leave> getLeaveById(int id) {
        return leaveRepository.findById(id);
    }

    // Apply a new leave
    public Leave applyLeave(Leave leave) {
        return leaveRepository.save(leave);
    }

    // Update leave
    public Leave updateLeave(int id, Leave leaveDetails) {
        return leaveRepository.findById(id).map(leave -> {
            leave.setEmployeeId(leaveDetails.getEmployeeId());
            leave.setStartDate(leaveDetails.getStartDate());
            leave.setEndDate(leaveDetails.getEndDate());
            leave.setReason(leaveDetails.getReason());
            leave.setStatus(leaveDetails.getStatus());
            return leaveRepository.save(leave);
        }).orElse(null);
    }

    // Delete leave
    public void deleteLeave(int id) {
        leaveRepository.deleteById(id);
    }
}
