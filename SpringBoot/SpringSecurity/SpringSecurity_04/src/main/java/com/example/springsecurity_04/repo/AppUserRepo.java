package com.example.springsecurity_04.repo;

import com.example.springsecurity_04.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepo extends JpaRepository<AppUser,String> {


    Optional<AppUser> findByEmail(String email);



    boolean existsByEmail(String email);


}
