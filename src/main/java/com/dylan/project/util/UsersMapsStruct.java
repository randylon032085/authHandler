package com.dylan.project.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.dylan.project.dto.users.request.CreateUsersRequest;
import com.dylan.project.dto.users.response.UsersResponse;
import com.dylan.project.model.Users;

@Mapper(componentModel = "spring")
public interface UsersMapsStruct {
    
    @Mapping(target = "roleName", source = "roles.name")
    UsersResponse toDto (Users users);


    Users toEntity (CreateUsersRequest createUser);
}
