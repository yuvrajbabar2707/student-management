package com.adhiandjava.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentId;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String mobileNumber;
    private String gender;
    private Integer age;
    private String city;
    private String state;
    private String country;
    private String address;
    private String collegeName;
    private String course;
    private String department;
    private Double fees;
    private Double marks;
    private Double percentage;
    private String grade;
    private Boolean active;
    private LocalDate admissionDate;
    private LocalDate birthDate;
}
