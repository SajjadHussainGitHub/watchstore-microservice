package com.eshop.userservice.controller;

import com.eshop.userservice.entity.Role;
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
@RequestMapping("/api/roles")
public class RoleController {

    private final UserDomainService userDomainService;

    public RoleController(UserDomainService userDomainService) {
        this.userDomainService = userDomainService;
    }

    @GetMapping
    public List<Role> findAll() { return userDomainService.findAllRoles(); }

    @GetMapping("/{id}")
    public Role findById(@PathVariable Long id) { return userDomainService.findRoleById(id); }

    @PostMapping
    public Role save(@RequestBody Role role) { return userDomainService.saveRole(role); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { userDomainService.deleteRole(id); }
}