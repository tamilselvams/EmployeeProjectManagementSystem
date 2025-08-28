package com.employee.project.service.impl;

import com.employee.project.entity.Attendance;
import com.employee.project.repository.AttendanceRepository;
import com.employee.project.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Override
    public Attendance createAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Attendance> getAllAttendances() {
        return attendanceRepository.findAll();
    }

    @Override
    public Attendance updateAttendance(Long id, Attendance attendance) {
       Attendance attendance1= getAttendanceById(id);
       attendance1.setCheckOut(attendance.getCheckOut());
       return attendanceRepository.save(attendance1);
    }

    @Override
    public void deleteAttendance(Long id) {
    attendanceRepository.deleteById(id);
    }
}
