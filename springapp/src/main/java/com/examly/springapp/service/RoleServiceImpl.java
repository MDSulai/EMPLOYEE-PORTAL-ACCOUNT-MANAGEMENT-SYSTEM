package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Role;
import com.examly.springapp.repository.RoleRepo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public Role addRole(Role role) {
        return roleRepo.save(role);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepo.findAll();
    }

    @Override
    public Role getRoleById(Integer id) {
        return roleRepo.findById(id).orElse(null);
    }

    @Override
    public Role updateRole(Integer id, Role role) {
        Role existingRole = roleRepo.findById(id).orElse(null);
        if (existingRole != null) {
            existingRole.setRoleName(role.getRoleName());
            return roleRepo.save(existingRole);
        }
        return null;
    }


@Override
public Page<Role> getRolesWithPagination(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return roleRepo.findAll(pageable);
}


}
