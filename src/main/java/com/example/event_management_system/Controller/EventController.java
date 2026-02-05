package com.example.event_management_system.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.event_management_system.Entity.EventEntity;
import com.example.event_management_system.Service.EventService;

@RestController
@RequestMapping("/events")
public class EventController {
    @Autowired
    private EventService service;
    
    @PostMapping("/add/{adminId}/{categoryId}")
    public EventEntity addEvent(@RequestBody EventEntity event,
                                @PathVariable Long adminId,
                                @PathVariable Long categoryId) {
        return service.addEvent(event, adminId, categoryId);
    }

    @GetMapping("/get")
    public List<EventEntity> getAllEvents() {
        return service.getAllEvents();
    }

    @GetMapping("/get/{id}")
    public EventEntity getEventById(@PathVariable Long id) {
        return service.getEventById(id);
    }

    @PutMapping("/update/{id}/{adminId}/{categoryId}")
    public String updateEvent(@PathVariable Long id,
                              @RequestBody EventEntity event,
                              @PathVariable Long adminId,
                              @PathVariable Long categoryId) {

        return service.updateEvent(id, event, adminId, categoryId)
                ? "Event updated successfully"
                : "Event not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        return service.deleteEvent(id)
                ? "Event deleted successfully"
                : "Event not found";
    }
}
