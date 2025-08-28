package com.employee.project.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long attId;

    private String date;

    private String checkIn;

    private String checkOut;

    @ManyToOne
    @JoinColumn(name = "employeeId")
    private Employee employee;

}
