package com.dylan.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.project.dto.roles.response.RolesResponse;
import com.dylan.project.service.RolesService;

@RestController
@RequestMapping("/api/roles")
public class RolesController {

    @Autowired
    private RolesService rolesService;

    @GetMapping
    public ResponseEntity<Page<RolesResponse>> getAllRoles (Pageable pageable){

        return new ResponseEntity<>(rolesService.getAllRoles(pageable), HttpStatus.OK);
    }
    
}
