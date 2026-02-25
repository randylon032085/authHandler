package com.dylan.project.util;



import org.mapstruct.Mapper;

import com.dylan.project.dto.roles.request.CreateRoleRequest;
import com.dylan.project.dto.roles.response.RolesResponse;
import com.dylan.project.model.Roles;

@Mapper(componentModel = "spring")
public interface RolesMapStruct {

    RolesResponse toDto (Roles role);

    Roles toEntity(CreateRoleRequest createRoleRequest);
    
}
