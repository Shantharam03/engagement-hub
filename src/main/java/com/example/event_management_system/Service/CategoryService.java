package com.example.event_management_system.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import com.example.event_management_system.Entity.CategoryEntity;
import com.example.event_management_system.Repository.CategoryRepository;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository repo;

    public CategoryEntity addCategory(CategoryEntity category) {
        return repo.save(category);
    }

    public List<CategoryEntity> getAllCategories() {
        return repo.findAll();
    }

    public CategoryEntity getCategoryById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public boolean updateCategory(Long id, CategoryEntity category) {

        if (!repo.existsById(id)) return false;

        CategoryEntity existing = repo.findById(id).orElseThrow();
        existing.setCategoryName(category.getCategoryName());

        repo.save(existing);
        return true;
    }

    public boolean deleteCategory(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
