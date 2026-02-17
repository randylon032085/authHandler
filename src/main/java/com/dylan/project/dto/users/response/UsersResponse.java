package com.dylan.project.dto.users.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsersResponse {

    private String roleName;
    private String firstname;
    private String lastname;
    
}
