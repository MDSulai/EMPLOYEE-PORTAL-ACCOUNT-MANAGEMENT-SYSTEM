package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.UserRoleMapping;
import com.examly.springapp.service.UserRoleMappingService;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    @Autowired
    private UserRoleMappingService userRoleMappingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserRoleMapping addUserRoleMapping(@RequestBody UserRoleMapping mapping) {
        return userRoleMappingService.addUserRoleMapping(mapping);
    }

    @GetMapping
    public List<UserRoleMapping> getAllUserRoleMappings() {
        return userRoleMappingService.getAllUserRoleMappings();
    }

    @GetMapping("/{id}")
    public UserRoleMapping getUserRoleMappingById(@PathVariable int id) {
        return userRoleMappingService.getUserRoleMappingById(id);
    }

    @PutMapping("/{id}")
    public UserRoleMapping updateUserRoleMapping(
            @PathVariable int id,
            @RequestBody UserRoleMapping mapping) {
        return userRoleMappingService.updateUserRoleMapping(id, mapping);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleMapping>> getByUserId(@PathVariable int userId) {

        List<UserRoleMapping> list =
                userRoleMappingService.getUserRoleMappingsByUserId(userId);

        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }

        return ResponseEntity.ok(list); 
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<UserRoleMapping> getByUserAndRole(
            @PathVariable int userId,
            @PathVariable int roleId) {

        UserRoleMapping mapping =
                userRoleMappingService.getUserRoleMappingByUserIdAndRoleId(userId, roleId);

        if (mapping == null) {
            return ResponseEntity.notFound().build(); 
        }

        return ResponseEntity.ok(mapping); 
    }
}
