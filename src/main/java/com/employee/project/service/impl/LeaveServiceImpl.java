package com.employee.project.service.impl;

import com.employee.project.entity.Leave;
import com.employee.project.repository.LeaveRepository;
import com.employee.project.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Override
    public Leave createLeave(Leave leave) {
        return leaveRepository.save(leave);
    }

    @Override
    public Leave getLeaveById(Long id) {
        return leaveRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    @Override
    public Leave updateLeave(Long id,Leave leave) {
       Leave leave1= getLeaveById(id);
       leave1.setLeaveId(leave.getLeaveId());
       return leaveRepository.save(leave1);
    }

    @Override
    public void deleteLeave(Long id) {
    leaveRepository.deleteById(id);
    }
}
