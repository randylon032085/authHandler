package com.dylan.project.repositories;



import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;

import com.dylan.project.model.Users;

public interface UsersRepositories extends JpaRepository <Users, Integer>{
    

    Users findByUsername (String username);

  List<Users> findByUsernameContaining (String username);
}
