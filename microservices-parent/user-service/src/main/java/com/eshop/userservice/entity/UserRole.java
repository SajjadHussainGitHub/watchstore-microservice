package com.eshop.userservice.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    public UserRoleId getId() { return id; }
    public void setId(UserRoleId id) { this.id = id; }
}