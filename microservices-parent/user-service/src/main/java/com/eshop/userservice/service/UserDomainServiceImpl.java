package com.eshop.userservice.service;
import com.eshop.userservice.entity.*;
import com.eshop.userservice.messaging.DomainEventPublisher;
import com.eshop.userservice.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserDomainServiceImpl implements UserDomainService {
    private final AppUserRepository users; private final RoleRepository roles; private final UserRoleRepository userRoles; private final DomainEventPublisher publisher;
    public UserDomainServiceImpl(AppUserRepository users, RoleRepository roles, UserRoleRepository userRoles, DomainEventPublisher publisher) { this.users = users; this.roles = roles; this.userRoles = userRoles; this.publisher = publisher; }
    @Override public List<AppUser> findAllUsers() { return users.findAll(); }
    @Override public AppUser findUserById(Long id) { return users.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found: " + id)); }
    @Override public AppUser saveUser(AppUser user) { AppUser saved = users.save(user); publisher.publish("USER_SAVED", saved); return saved; }
    @Override public void deleteUser(Long id) { users.deleteById(id); }
    @Override public List<Role> findAllRoles() { return roles.findAll(); }
    @Override public Role findRoleById(Long id) { return roles.findById(id).orElseThrow(() -> new EntityNotFoundException("Role not found: " + id)); }
    @Override public Role saveRole(Role role) { Role saved = roles.save(role); publisher.publish("ROLE_SAVED", saved); return saved; }
    @Override public void deleteRole(Long id) { roles.deleteById(id); }
    @Override public List<UserRole> findAllUserRoles() { return userRoles.findAll(); }
    @Override public UserRole findUserRoleById(UserRoleId id) { return userRoles.findById(id).orElseThrow(() -> new EntityNotFoundException("UserRole not found")); }
    @Override public UserRole saveUserRole(UserRole userRole) { UserRole saved = userRoles.save(userRole); publisher.publish("USER_ROLE_SAVED", saved); return saved; }
    @Override public void deleteUserRole(UserRoleId id) { userRoles.deleteById(id); }
}
