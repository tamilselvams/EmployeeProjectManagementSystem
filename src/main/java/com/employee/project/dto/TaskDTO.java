package com.employee.project.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {
    private Long taskId;
    private String taskName;
    private String status;
    private double deadLine;

    private Long projectId;  // instead of Project object
    private Long employeeId; // instead of Employee object
}
