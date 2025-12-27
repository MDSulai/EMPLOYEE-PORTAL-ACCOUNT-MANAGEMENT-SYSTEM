package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.Role;

public interface RoleService {

    Role addRole(Role role);

    List<Role> getAllRoles();

    Role getRoleById(Integer id);

    Role updateRole(Integer id, Role role);
    Page<Role> getRolesWithPagination(int page, int size);

}
