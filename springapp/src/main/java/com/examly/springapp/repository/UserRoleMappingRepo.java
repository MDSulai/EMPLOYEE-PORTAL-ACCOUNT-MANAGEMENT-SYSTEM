package com.examly.springapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.UserRoleMapping;

@Repository
public interface UserRoleMappingRepo extends JpaRepository<UserRoleMapping, Integer> {

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id = :userId")
    List<UserRoleMapping> findByUserId(@Param("userId") int userId);

    @Query("SELECT u FROM UserRoleMapping u WHERE u.user.id = :userId AND u.role.id = :roleId")
    Optional<UserRoleMapping> findByUserIdAndRoleId(
            @Param("userId") int userId,
            @Param("roleId") int roleId
    );
}
