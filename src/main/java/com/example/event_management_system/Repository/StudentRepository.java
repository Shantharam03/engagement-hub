package com.example.event_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_management_system.Entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Long>{

}
