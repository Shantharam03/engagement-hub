package com.example.event_management_system.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

import com.example.event_management_system.Entity.AdminEntity;
import com.example.event_management_system.Entity.CategoryEntity;
import com.example.event_management_system.Entity.EventEntity;
import com.example.event_management_system.Repository.AdminRepository;
import com.example.event_management_system.Repository.CategoryRepository;
import com.example.event_management_system.Repository.EventRepository;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepo;

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    public EventEntity addEvent(EventEntity event, Long adminId, Long categoryId) {

        AdminEntity admin = adminRepo.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        CategoryEntity category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        event.setAdmin(admin);       
        event.setCategory(category);

        return eventRepo.save(event);
    }

    public List<EventEntity> getAllEvents() {
        return eventRepo.findAll();
    }

    public EventEntity getEventById(Long id) {
        return eventRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    public boolean updateEvent(Long id, EventEntity event, Long adminId, Long categoryId) {

        if (!eventRepo.existsById(id)) return false;

        EventEntity existing = eventRepo.findById(id).orElseThrow();

        AdminEntity admin = adminRepo.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        CategoryEntity category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        existing.setTitle(event.getTitle());
        existing.setDescription(event.getDescription());
        existing.setDate(event.getDate());
        existing.setTime(event.getTime());
        existing.setVenue(event.getVenue());
        existing.setAdmin(admin);
        existing.setCategory(category);

        eventRepo.save(existing);
        return true;
    }

    public boolean deleteEvent(Long id) {
        if (!eventRepo.existsById(id)) return false;
        eventRepo.deleteById(id);
        return true;
    }
}
