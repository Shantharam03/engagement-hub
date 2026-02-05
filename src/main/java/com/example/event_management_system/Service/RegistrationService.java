package com.example.event_management_system.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.example.event_management_system.Entity.EventEntity;
import com.example.event_management_system.Entity.MicroEventEntity;
import com.example.event_management_system.Entity.RegistrationEntity;
import com.example.event_management_system.Entity.StudentEntity;
import com.example.event_management_system.Repository.EventRepository;
import com.example.event_management_system.Repository.MicroEventRepository;
import com.example.event_management_system.Repository.RegistrationRepository;
import com.example.event_management_system.Repository.StudentRepository;

@Service
public class RegistrationService {
   @Autowired
    private RegistrationRepository registrationRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private EventRepository eventRepo;

    @Autowired
    private MicroEventRepository microEventRepo;

    public RegistrationEntity registerForEvent(Long studentId, Long eventId) {

        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        EventEntity event = eventRepo.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        RegistrationEntity registration = new RegistrationEntity();
        registration.setStudent(student);
        registration.setEvent(event);
        registration.setMicroEvent(null);
        registration.setRegisteredAt(LocalDateTime.now());

        return registrationRepo.save(registration);
    }

    public RegistrationEntity registerForMicroEvent(Long studentId, Long microEventId) {

        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        MicroEventEntity microEvent = microEventRepo.findById(microEventId)
                .orElseThrow(() -> new RuntimeException("Micro-event not found"));

        RegistrationEntity registration = new RegistrationEntity();
        registration.setStudent(student);
        registration.setMicroEvent(microEvent);
        registration.setEvent(null);
        registration.setRegisteredAt(LocalDateTime.now());

        return registrationRepo.save(registration);
    }

    public List<RegistrationEntity> getAllRegistrations() {
        return registrationRepo.findAll();
    }

    public RegistrationEntity getRegistrationById(Long id) {
        return registrationRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Registration not found"));
    }

    public boolean deleteRegistration(Long id) {
        if (!registrationRepo.existsById(id)) return false;
        registrationRepo.deleteById(id);
        return true;
    }
}
