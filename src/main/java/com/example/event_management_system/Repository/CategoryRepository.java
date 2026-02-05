package com.example.event_management_system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.event_management_system.Entity.CategoryEntity;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long>{

}
