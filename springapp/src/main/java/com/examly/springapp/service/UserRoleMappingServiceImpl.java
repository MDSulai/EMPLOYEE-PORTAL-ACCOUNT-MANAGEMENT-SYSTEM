package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.repository.UserRoleMappingRepo;

@Service
public class UserRoleMappingServiceImpl implements UserRoleMappingService {

    @Autowired
    private UserRoleMappingRepo userRoleMappingRepo;

    @Override
    public UserRoleMapping addUserRoleMapping(UserRoleMapping mapping) {
        return userRoleMappingRepo.save(mapping);
    }

    @Override
    public List<UserRoleMapping> getAllUserRoleMappings() {
        return userRoleMappingRepo.findAll();
    }

    @Override
    public UserRoleMapping getUserRoleMappingById(int id) {
        return userRoleMappingRepo.findById(id).orElse(null);
    }

    @Override
    public UserRoleMapping updateUserRoleMapping(int id, UserRoleMapping mapping) {
        UserRoleMapping existing = userRoleMappingRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setUser(mapping.getUser());
            existing.setRole(mapping.getRole());
            return userRoleMappingRepo.save(existing);
        }
        return null;
    }

    @Override
    public List<UserRoleMapping> getUserRoleMappingsByUserId(int userId) {
        return userRoleMappingRepo.findByUserId(userId);
    }

    @Override
    public UserRoleMapping getUserRoleMappingByUserIdAndRoleId(int userId, int roleId) {
        return userRoleMappingRepo
                .findByUserIdAndRoleId(userId, roleId)
                .orElse(null); 
    }
}
