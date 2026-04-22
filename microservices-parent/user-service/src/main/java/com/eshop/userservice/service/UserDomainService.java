package com.eshop.userservice.service;
import com.eshop.userservice.entity.*;
import java.util.List;
public interface UserDomainService {
    List<AppUser> findAllUsers(); AppUser findUserById(Long id); AppUser saveUser(AppUser user); void deleteUser(Long id);
    List<Role> findAllRoles(); Role findRoleById(Long id); Role saveRole(Role role); void deleteRole(Long id);
    List<UserRole> findAllUserRoles(); UserRole findUserRoleById(UserRoleId id); UserRole saveUserRole(UserRole userRole); void deleteUserRole(UserRoleId id);
}
