package com.employee.project.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {
    private Long clientId;
    private String clientName;
    private String clientEmail;
    private String clientNumber;
    private String contactNumber;

    private List<Long> projectIds; // instead of full Project list
}
