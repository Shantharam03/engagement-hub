package com.example.event_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_management_system.Entity.EventEntity;

public interface EventRepository extends JpaRepository<EventEntity, Long>{

}
