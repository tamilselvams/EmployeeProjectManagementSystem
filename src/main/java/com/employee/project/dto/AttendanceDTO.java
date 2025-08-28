package com.employee.project.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceDTO {
    private Long attId;
    private String date;
    private String checkIn;
    private String checkOut;

    private Long employeeId; // instead of Employee object
}
