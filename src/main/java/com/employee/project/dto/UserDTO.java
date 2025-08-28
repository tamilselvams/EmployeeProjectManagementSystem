package com.employee.project.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDTO {

    private Long userId;
    private String userName;
    private String role;
    private Long employeeId; // instead of Employee object

}
