package com.example.event_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_management_system.Entity.RegistrationEntity;

public interface RegistrationRepository extends JpaRepository<RegistrationEntity, Long>{

}
