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
@Table(name = "Admins")
public class AdminEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long adminID;
    private String universityID;
    private String name;
    private String email;
    private String password;
    private String department;
    private LocalDateTime createdAt;

    public AdminEntity() { this.createdAt = LocalDateTime.now();} 
}