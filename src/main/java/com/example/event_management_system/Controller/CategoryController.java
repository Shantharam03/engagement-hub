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
import com.example.event_management_system.Entity.CategoryEntity;
import com.example.event_management_system.Service.CategoryService;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService service;

    @PostMapping("/add")
    public CategoryEntity addCategory(@RequestBody CategoryEntity category) {
        return service.addCategory(category);
    }

    @GetMapping("/get")
    public List<CategoryEntity> getAllCategories() {
        return service.getAllCategories();
    }

    @GetMapping("/get/{id}")
    public CategoryEntity getCategoryById(@PathVariable Long id) {
        return service.getCategoryById(id);
    }

    @PutMapping("/update/{id}")
    public String updateCategory(@PathVariable Long id,
                                 @RequestBody CategoryEntity category) {
        return service.updateCategory(id, category)
                ? "Category updated successfully"
                : "Category not found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCategory(@PathVariable Long id) {
        return service.deleteCategory(id)
                ? "Category deleted successfully"
                : "Category not found";
    }
}
