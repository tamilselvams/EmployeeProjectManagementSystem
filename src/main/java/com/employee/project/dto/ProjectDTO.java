package com.employee.project.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDTO {
    private Long projectId;
    private String projectName;
    private String clientName;
    private String deadLine;
    private String status;

    private Long clientId;          // instead of full Client object
    private List<Long> employeeIds; // employees working on project
    private List<Long> taskIds;     // tasks in this project
}
