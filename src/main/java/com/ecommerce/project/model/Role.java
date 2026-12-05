package com.ecommerce.project.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Integer roleId;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, name = "role_name")
    private AppRole roleName;


    // User <----> Role
    // Inverse side of the relationship
    @ManyToMany(mappedBy = "roles")
    private Set<User> users = new HashSet<>();


    // 1. No-argument constructor
    public Role() {
    }


    // 2. Parameterized constructor
    public Role(AppRole roleName) {
        this.roleName = roleName;
    }


    // 3. Getters and Setters

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }


    public AppRole getRoleName() {
        return roleName;
    }

    public void setRoleName(AppRole roleName) {
        this.roleName = roleName;
    }


    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }


    // Manual equivalent of @ToString.Exclude
    // We intentionally DON'T include users here.
    @Override
    public String toString() {
        return "Role{" +
                "roleId=" + roleId +
                ", roleName=" + roleName +
                '}';
    }
}