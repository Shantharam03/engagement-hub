package com.example.event_management_system.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.event_management_system.Entity.CategoryEntity;
import com.example.event_management_system.Entity.MicroEventEntity;
import com.example.event_management_system.Entity.StudentEntity;
import com.example.event_management_system.Repository.CategoryRepository;
import com.example.event_management_system.Repository.MicroEventRepository;
import com.example.event_management_system.Repository.StudentRepository;

@Service
public class MicroEventService {
    @Autowired
    private MicroEventRepository microEventRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    public MicroEventEntity addMicroEvent(MicroEventEntity microEvent, Long studentId, Long categoryId) {

        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        CategoryEntity category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        microEvent.setStudent(student);    
        microEvent.setCategory(category); 

        return microEventRepo.save(microEvent);
    }

    public List<MicroEventEntity> getAllMicroEvents() {
        return microEventRepo.findAll();
    }

    public MicroEventEntity getMicroEventById(Long id) {
        return microEventRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Micro-event not found"));
    }

    public boolean updateMicroEvent(Long id, MicroEventEntity microEvent, Long studentId, Long categoryId) {

        if (!microEventRepo.existsById(id)) return false;

        MicroEventEntity existing = microEventRepo.findById(id).orElseThrow();

        StudentEntity student = studentRepo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        CategoryEntity category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        existing.setTitle(microEvent.getTitle());
        existing.setDescription(microEvent.getDescription());
        existing.setDate(microEvent.getDate());
        existing.setTime(microEvent.getTime());
        existing.setVenue(microEvent.getVenue());
        existing.setMaxParticipants(microEvent.getMaxParticipants());
        existing.setStudent(student);
        existing.setCategory(category);

        microEventRepo.save(existing);
        return true;
    }

    public boolean deleteMicroEvent(Long id) {
        if (!microEventRepo.existsById(id)) return false;
        microEventRepo.deleteById(id);
        return true;
    }
}
