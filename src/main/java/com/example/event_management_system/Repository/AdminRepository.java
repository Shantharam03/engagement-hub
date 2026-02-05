package com.example.event_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_management_system.Entity.AdminEntity;

public interface AdminRepository extends JpaRepository<AdminEntity, Long>{

}
