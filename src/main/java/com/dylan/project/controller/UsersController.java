package com.dylan.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dylan.project.dto.users.response.UsersResponse;
import com.dylan.project.model.Users;
import com.dylan.project.service.UsersService;



@RestController
@RequestMapping("/api/users")
public class UsersController {

    @Autowired
    private UsersService usersServ;

    @GetMapping("/all")
    public ResponseEntity<Page<UsersResponse>> getAllUsers (Pageable pageable){

        return new ResponseEntity<>(usersServ.getAllUsers(pageable), HttpStatus.OK);
    }

    @GetMapping("/test1")
    public String test1 (){

        return "test1";
    }

    @GetMapping("/test2")
    public String test2 (){

        return "test2";
    }
    
    @GetMapping("/test3")
    public String test3 (){

        return "test3";
    }
    


    @GetMapping("/test4")
    public String test4 (){

        return "test4";
    }
    

    @GetMapping("/get-user/{username}")
    public ResponseEntity<?> getUser (@PathVariable String username){

        

        return new ResponseEntity<>(usersServ.getUsername(username), HttpStatus.FOUND);
    }

    @GetMapping("/get-userContains/{username}")
    public ResponseEntity<?> getUsers (@PathVariable String username){

        return new ResponseEntity<>(usersServ.getUsers(username), HttpStatus.FOUND);
    }
    
}
