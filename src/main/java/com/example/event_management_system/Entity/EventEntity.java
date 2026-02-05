package com.example.event_management_system.Entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "events")
public class EventEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long eventId;
    private String title;
    private String description;
    private LocalDate date;
    private LocalTime time;
    private String venue;

    @ManyToOne
    @JoinColumn(name = "adminId")
    private AdminEntity admin;
    
    @ManyToOne
    @JoinColumn(name="categoryId")
    private CategoryEntity category;
}
