package com.eshop.userservice.controller;

import com.eshop.userservice.entity.UserRole;
import com.eshop.userservice.entity.UserRoleId;
import com.eshop.userservice.service.UserDomainService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

    private final UserDomainService userDomainService;

    public UserRoleController(UserDomainService userDomainService) {
        this.userDomainService = userDomainService;
    }

    @GetMapping
    public List<UserRole> findAll() { return userDomainService.findAllUserRoles(); }

    @GetMapping("/{userId}/{roleId}")
    public UserRole findById(@PathVariable Long userId, @PathVariable Long roleId) {
        UserRoleId id = new UserRoleId();
        id.setUserId(userId);
        id.setRoleId(roleId);
        return userDomainService.findUserRoleById(id);
    }

    @PostMapping
    public UserRole save(@RequestBody UserRole userRole) { return userDomainService.saveUserRole(userRole); }

    @DeleteMapping("/{userId}/{roleId}")
    public void delete(@PathVariable Long userId, @PathVariable Long roleId) {
        UserRoleId id = new UserRoleId();
        id.setUserId(userId);
        id.setRoleId(roleId);
        userDomainService.deleteUserRole(id);
    }
}