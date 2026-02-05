package com.example.event_management_system.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.event_management_system.Entity.AdminEntity;
import com.example.event_management_system.Repository.AdminRepository;
@Service
public class AdminService {
    @Autowired
    private AdminRepository repo;

    public AdminEntity addadmin(AdminEntity entity){
        repo.save(entity);
        return entity;
    }
    public List<AdminEntity> getalladmin(){
        return repo.findAll();
    }
    public AdminEntity getadminbyid(Long id){
        return repo.findById(id).orElseThrow();
    }
    public boolean deleteadmin(Long id){
        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }else{
            return false;
        }
    }
    public boolean updateadmin(Long id, AdminEntity entity) {
    if (repo.existsById(id)) {
        AdminEntity existing = repo.findById(id).orElseThrow();

        existing.setName(entity.getName());
        existing.setEmail(entity.getEmail());
        existing.setPassword(entity.getPassword());
        existing.setDepartment(entity.getDepartment());
        existing.setUniversityID(entity.getUniversityID());

        repo.save(existing);
        return true;
    } else {
        return false;
    }
}

}
