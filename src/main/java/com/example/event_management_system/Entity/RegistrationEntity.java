package com.example.event_management_system.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "registrations")
public class RegistrationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long registrationID;
    private LocalDateTime registeredAt;

    @ManyToOne
    @JoinColumn(name = "studentId", nullable = false)
    private StudentEntity student;

    @ManyToOne
    @JoinColumn(name = "eventId")
    private EventEntity event;

    @ManyToOne
    @JoinColumn(name = "microeventId")
    private MicroEventEntity microEvent;
}
