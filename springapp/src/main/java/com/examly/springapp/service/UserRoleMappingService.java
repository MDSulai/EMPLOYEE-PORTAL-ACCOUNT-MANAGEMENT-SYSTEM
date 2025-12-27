package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.UserRoleMapping;

public interface UserRoleMappingService {

    UserRoleMapping addUserRoleMapping(UserRoleMapping mapping);

    List<UserRoleMapping> getAllUserRoleMappings();

    UserRoleMapping getUserRoleMappingById(int id);

    UserRoleMapping updateUserRoleMapping(int id, UserRoleMapping mapping);

    List<UserRoleMapping> getUserRoleMappingsByUserId(int userId);

    UserRoleMapping getUserRoleMappingByUserIdAndRoleId(int userId, int roleId);
}
