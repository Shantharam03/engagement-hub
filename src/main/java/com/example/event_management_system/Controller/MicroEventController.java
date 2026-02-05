package com.example.event_management_system.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import com.example.event_management_system.Entity.MicroEventEntity;
import com.example.event_management_system.Service.MicroEventService;

@RestController
@RequestMapping("micro-events")
public class MicroEventController {
    @Autowired
    private MicroEventService service;

    @PostMapping("/add/{studentId}/{categoryId}")
    public MicroEventEntity addMicroEvent(@RequestBody MicroEventEntity microEvent,
                                          @PathVariable Long studentId,
                                          @PathVariable Long categoryId) {
        return service.addMicroEvent(microEvent, studentId, categoryId);
    }

    @GetMapping("/get")
    public List<MicroEventEntity> getAllMicroEvents() {
        return service.getAllMicroEvents();
    }

    @GetMapping("/get/{id}")
    public MicroEventEntity getMicroEventById(@PathVariable Long id) {
        return service.getMicroEventById(id);
    }

    @PutMapping("/update/{id}/{studentId}/{categoryId}")
    public String updateMicroEvent(@PathVariable Long id,
                                   @RequestBody MicroEventEntity microEvent,
                                   @PathVariable Long studentId,
                                   @PathVariable Long categoryId) {

        return service.updateMicroEvent(id, microEvent, studentId, categoryId)
                ? "Micro-event updated successfully"
                : "Micro-event not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMicroEvent(@PathVariable Long id) {
        return service.deleteMicroEvent(id)
                ? "Micro-event deleted successfully"
                : "Micro-event not found";
    }
}
