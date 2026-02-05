package com.example.event_management_system.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.event_management_system.Entity.AdminEntity;
import com.example.event_management_system.Service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService service;

    @PostMapping("/add")
    public AdminEntity addAdmin(@RequestBody AdminEntity entity){
        return this.service.addadmin(entity);
    }
    @GetMapping("/get")
    public List<AdminEntity> getAllAdmin(){
        return this.service.getalladmin();
    }
    @GetMapping("/get/{id}")
    public AdminEntity getAdminById(@PathVariable Long id){
        return this.service.getadminbyid(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteAdmin(@PathVariable Long id){
        boolean value = this.service.deleteadmin(id);
        if(value){
            return "Admin deleted successfully";
        }else{
            return "Admin not found";
        }
    }
    @PutMapping("/update/{id}")
    public String updateAdmin(@PathVariable Long id, @RequestBody AdminEntity entity) {
        boolean value = this.service.updateadmin(id, entity);
        if (value) {
            return "Admin updated successfully";
        } else {
            return "Admin not found";
        }
    }
}
