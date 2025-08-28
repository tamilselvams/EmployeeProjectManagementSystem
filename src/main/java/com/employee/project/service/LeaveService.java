package com.employee.project.service;

import com.employee.project.entity.Leave;

import java.util.List;

public interface LeaveService {

    Leave createLeave(Leave leave);
    Leave getLeaveById(Long id);
    List<Leave> getAllLeaves();
    Leave updateLeave(Long id,Leave leave);
    void deleteLeave(Long id);

}
