package com.example.event_management_system.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.example.event_management_system.Entity.StudentEntity;
import com.example.event_management_system.Repository.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    public StudentEntity addStudent(StudentEntity entity){
        return repo.save(entity);
    }

    public List<StudentEntity> getAllStudents() {
        return repo.findAll();
    }

    public StudentEntity getStudentById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public boolean updateStudent(Long id, StudentEntity student) {

        if (!repo.existsById(id)) return false;

        StudentEntity existing = repo.findById(id).orElseThrow();

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setDepartment(student.getDepartment());
        existing.setYear(student.getYear());
        existing.setRollNumber(student.getRollNumber());
        existing.setPassword(student.getPassword());

        repo.save(existing);
        return true;
    }

    public boolean deleteStudent(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
