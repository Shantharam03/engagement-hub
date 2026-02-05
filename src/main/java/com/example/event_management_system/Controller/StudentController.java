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
import com.example.event_management_system.Entity.StudentEntity;
import com.example.event_management_system.Service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService service;

    @PostMapping("/add")
    public StudentEntity addEntity(@RequestBody StudentEntity entity){
        return service.addStudent(entity);
    }

    @GetMapping("/get")
    public List<StudentEntity> getAllEntities(){
        return service.getAllStudents();
    }

    @GetMapping("/get/{id}")
    public StudentEntity getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @RequestBody StudentEntity student) {
        return service.updateStudent(id, student)
                ? "Student updated successfully"
                : "Student not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return service.deleteStudent(id)
                ? "Student deleted successfully"
                : "Student not found";
    }
}
