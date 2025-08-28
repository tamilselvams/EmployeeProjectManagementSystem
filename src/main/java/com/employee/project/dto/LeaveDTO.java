package com.employee.project.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveDTO {
    private Long leaveId;
    private String fromDate;
    private String toDate;
    private String status;

    private Long employeeId; // instead of Employee object
}
