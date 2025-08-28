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
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    private String employeeName;

    private String emailId;

    private  String designation;

    private  double salary;

    private Long phoneNumber;

    @ManyToOne
    @JoinColumn(name = "managerId")
    private Employee manager;

    @OneToMany(mappedBy = "manager",cascade = CascadeType.ALL)
    private List<Employee> subordinates;

    @ManyToMany(mappedBy = "employees",cascade = CascadeType.ALL)
    private List<Project> projects;

    @OneToMany(mappedBy = "employee",cascade = CascadeType.ALL)
    private List<Task> tasks;

    @OneToMany(mappedBy = "employee",cascade = CascadeType.ALL)
    private List<Attendance> attendances;

    @OneToMany(mappedBy = "employee",cascade = CascadeType.ALL)
    private List<Leave> leaves;

    @OneToOne(mappedBy = "employee" , cascade = CascadeType.ALL)
    private User user;

}
