package com.eshop.userservice.controller;

import com.eshop.userservice.entity.AppUser;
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
@RequestMapping("/api/users")
public class AppUserController {

    private final UserDomainService userDomainService;

    public AppUserController(UserDomainService userDomainService) {
        this.userDomainService = userDomainService;
    }

    @GetMapping
    public List<AppUser> findAll() { return userDomainService.findAllUsers(); }

    @GetMapping("/{id}")
    public AppUser findById(@PathVariable Long id) { return userDomainService.findUserById(id); }

    @PostMapping
    public AppUser save(@RequestBody AppUser user) { return userDomainService.saveUser(user); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { userDomainService.deleteUser(id); }
}