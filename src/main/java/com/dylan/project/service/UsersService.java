package com.dylan.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.project.dto.roles.request.CreateRoleRequest;
import com.dylan.project.dto.users.request.CreateUsersRequest;
import com.dylan.project.dto.users.response.UsersResponse;
import com.dylan.project.exception.UsernameNotFoundException;
import com.dylan.project.exception.UsersNotFoundException;
import com.dylan.project.model.Roles;
import com.dylan.project.model.Users;
import com.dylan.project.repositories.RolesRepositories;
import com.dylan.project.repositories.UsersRepositories;

import com.dylan.project.util.UsersMapsStruct;

@Service
public class UsersService {

    @Autowired
    private UsersRepositories usersRepositories;

    @Autowired
    private UsersMapsStruct usersMapsStruct;

    @Autowired
    private RolesRepositories rolesRepo;

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtService jwtService;

    @Transactional(readOnly = true)
    public Page<UsersResponse> getAllUsers (Pageable pageable){

        return usersRepositories.findAll(pageable).map(usersMapsStruct::toDto);
    }

    @Transactional
    public UsersResponse createNewUser (CreateUsersRequest createUser){

        BCryptPasswordEncoder bc = new BCryptPasswordEncoder(12);

        Users user = usersMapsStruct.toEntity(createUser);

        user.setPassword(bc.encode(user.getPassword()));

        Roles role = rolesRepo.findById(createUser.getRoleId()).orElseThrow(()-> new RuntimeException("Role id not found " + createUser.getRoleId()));
        user.setRoles(role);

        Users saveUser = usersRepositories.save(user);

        return usersMapsStruct.toDto(saveUser);


    }

    public String verify(Users users) {
        
        Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(users.getUsername(), users.getPassword()));

        if(auth.isAuthenticated())
            return jwtService.generateToken(users.getUsername());
        return "Failed";

    }

    @Transactional(readOnly = true)
    public UsersResponse getUsername (String username){

        Users user = usersRepositories.findByUsername(username);

        if(user == null){

            throw new UsernameNotFoundException("Username not found");
        }

        return usersMapsStruct.toDto(user);

    }

    @Transactional(readOnly = true)
    public List<UsersResponse> getUsers (String username){

        List<Users> user =usersRepositories.findByUsernameContaining(username);

        if(user.isEmpty()){
            throw new UsersNotFoundException("Users not found ");
        }

        return usersMapsStruct.toDtoContains(user);
        
    }

    
    
}
