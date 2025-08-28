package com.employee.project.controller;

import com.employee.project.entity.Leave;
import com.employee.project.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;



    @PostMapping("/createLeave")
    public Leave createLeave(@RequestBody Leave leave){
        return leaveService.createLeave(leave);
    }

    @GetMapping("/getLeaveById/{id}")
    public Leave getLeaveById(@PathVariable Long id){
        return leaveService.getLeaveById(id);
    }

    @GetMapping("/getAllLeaves")
    public List<Leave> getAllLeaves(){
        return leaveService.getAllLeaves();
    }

    @PutMapping("/updateLeave/{id}")
    public Leave updateLeave(@PathVariable Long id,@RequestBody Leave leave){
        return leaveService.updateLeave(id, leave);
    }

    @DeleteMapping("/deleteLeave")
    public void deleteLeave(@PathVariable Long id){
        leaveService.deleteLeave(id);
    }
}
