package com.example.event_management_system.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "students")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long studentID;
    private String rollNumber;
    private String name;
    private String email;
    private String password;
    private String department;
    private int year;
    private LocalDateTime createdAt;

    public StudentEntity(){
        this.createdAt = LocalDateTime.now();
    }
}