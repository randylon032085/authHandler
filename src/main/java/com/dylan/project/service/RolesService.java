package com.dylan.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dylan.project.dto.roles.request.CreateRoleRequest;
import com.dylan.project.dto.roles.response.RolesResponse;
import com.dylan.project.dto.users.response.UsersResponse;
import com.dylan.project.model.Roles;
import com.dylan.project.repositories.RolesRepositories;
import com.dylan.project.util.RolesMapStruct;

@Service
public class RolesService {

    @Autowired
    private RolesRepositories rolesRepo;

    @Autowired
    private RolesMapStruct rolesMapStruct;

    @Transactional(readOnly = true)
    public Page<RolesResponse> getAllRoles(Pageable pageable){

        return rolesRepo.findAll(pageable).map(rolesMapStruct::toDto);
    }

    @Transactional
    public RolesResponse createNewRole (CreateRoleRequest createRoleRequest){

        Roles roles = rolesMapStruct.toEntity(createRoleRequest);

        Roles saveRoles = rolesRepo.save(roles);

        return rolesMapStruct.toDto(saveRoles);

        

    }
    
}
