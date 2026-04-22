package com.eshop.userservice.repository;

import com.eshop.userservice.entity.UserRole;
import com.eshop.userservice.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
}