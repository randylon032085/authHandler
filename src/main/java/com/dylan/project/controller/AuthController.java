package com.dylan.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.project.dto.users.request.CreateUsersRequest;
import com.dylan.project.dto.users.response.UsersResponse;
import com.dylan.project.model.Users;
import com.dylan.project.service.UsersService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/auth")
public class AuthController {
    
    @Autowired
    private UsersService usersServ;

    @PostMapping("/create")
    public ResponseEntity<UsersResponse> createNewUser (@Valid @RequestBody CreateUsersRequest createUsersRequest){
        
        UsersResponse createUser = usersServ.createNewUser(createUsersRequest);
        return new ResponseEntity<>(createUser, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public String loginUser (@RequestBody Users users){

        return usersServ.verify(users);
    } 
}
