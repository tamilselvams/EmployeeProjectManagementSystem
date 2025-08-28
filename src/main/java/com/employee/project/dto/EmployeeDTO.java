package com.employee.project.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long employeeId;
    private String employeeName;
    private String emailId;
    private String designation;
    private double salary;
    private Long phoneNumber;

    private Long managerId; // instead of full Employee object
    private List<Long> projectIds; // instead of full Project list
    private List<Long> taskIds;    // instead of full Task list
}
