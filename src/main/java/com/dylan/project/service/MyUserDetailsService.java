package com.dylan.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.dylan.project.model.UserPrincipal;
import com.dylan.project.model.Users;
import com.dylan.project.repositories.UsersRepositories;

@Service
public class MyUserDetailsService implements UserDetailsService{

    @Autowired
    private UsersRepositories userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       
        Users users = userRepo.findByUsername(username);

        if(users == null){
            System.out.println("User not found " + users);

            throw new UsernameNotFoundException("User not found " + username);

        }

        return new UserPrincipal(users);
    }
    
}
