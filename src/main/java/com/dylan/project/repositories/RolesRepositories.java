package com.dylan.project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.project.model.Roles;

public interface RolesRepositories extends JpaRepository<Roles, Integer> {
    
}
