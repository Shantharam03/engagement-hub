package com.example.event_management_system.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_management_system.Entity.RegistrationEntity;
import com.example.event_management_system.Service.RegistrationService;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {
    @Autowired
    private RegistrationService service;
    
    @PostMapping("/event/{studentId}/{eventId}")
    public RegistrationEntity registerForEvent(@PathVariable Long studentId,
                                               @PathVariable Long eventId) {
        return service.registerForEvent(studentId, eventId);
    }

    @PostMapping("/micro-event/{studentId}/{microEventId}")
    public RegistrationEntity registerForMicroEvent(@PathVariable Long studentId,
                                                     @PathVariable Long microEventId) {
        return service.registerForMicroEvent(studentId, microEventId);
    }

    @GetMapping("/get")
    public List<RegistrationEntity> getAllRegistrations() {
        return service.getAllRegistrations();
    }

    @GetMapping("/get/{id}")
    public RegistrationEntity getRegistrationById(@PathVariable Long id) {
        return service.getRegistrationById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteRegistration(@PathVariable Long id) {
        return service.deleteRegistration(id)
                ? "Registration deleted successfully"
                : "Registration not found";
    }
}
