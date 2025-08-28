package com.employee.project.controller;


import com.employee.project.entity.Attendance;
import com.employee.project.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/createAttendance")
    public Attendance createAttendance(@RequestBody Attendance attendance){
        return attendanceService.createAttendance(attendance);
    }

    @GetMapping("/getAttendanceById/{id}")
    public Attendance getAttendanceById(@PathVariable Long id){
        return attendanceService.getAttendanceById(id);
    }

    @GetMapping("/getAllAttendance")
    public List<Attendance> getAllAttendance(){
        return attendanceService.getAllAttendances();
    }

    @PutMapping("/updateAttendance/{id}")
    public Attendance updateAttendance(@PathVariable Long id,@RequestBody Attendance attendance){
        return attendanceService.updateAttendance(id, attendance);
    }

    @DeleteMapping("/deleteAttendance")
    public void deleteAttendance(@PathVariable Long id){
        attendanceService.deleteAttendance(id);
    }

}
