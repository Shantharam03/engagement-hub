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
@Table(name = "micro_events")
public class MicroEventEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long microeventId;
    private String title;
    private String description;
    private LocalDate date;
    private LocalTime time;
    private String venue;
    private int maxParticipants;

    @ManyToOne
    @JoinColumn(name = "studentId")
    private StudentEntity student;

    @ManyToOne
    @JoinColumn(name = "categoryId")
    private CategoryEntity category;
}
