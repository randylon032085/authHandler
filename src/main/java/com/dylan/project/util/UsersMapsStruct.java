package com.dylan.project.util;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import com.dylan.project.dto.users.request.CreateUsersRequest;
import com.dylan.project.dto.users.response.UsersResponse;
import com.dylan.project.model.Users;

@Mapper(componentModel = "spring")
public interface UsersMapsStruct {
    
    @Mapping(target = "roleName", source = "roles.name")
    UsersResponse toDto (Users users);

    @Mapping(target = "roleName", source = "roles.name")
    List<UsersResponse> toDtoContains (List<Users> users);


    Users toEntity (CreateUsersRequest createUser);
}
