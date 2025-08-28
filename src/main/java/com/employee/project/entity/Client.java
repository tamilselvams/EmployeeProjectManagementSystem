package com.employee.project.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    private  String clientName;

    private String clientEmail;

    private String clientNumber;

    private String contactNumber;

    @OneToMany(mappedBy = "client",cascade = CascadeType.ALL)
    private List<Project> projects;


}
