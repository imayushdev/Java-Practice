package com.example.springsecurity_04.Config;

import com.example.springsecurity_04.entity.AppUser;
import com.example.springsecurity_04.repo.AppUserRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private final AppUserRepo repo;

    public CustomUserDetailService(AppUserRepo repo) {
        this.repo = repo;
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        System.out.println("User Email : "+email);
        AppUser appUser=repo.findByEmail(email.toLowerCase())
                .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
        System.out.println(appUser);
        PasswordEncoder encoder = null;
        //System.out.println("Encoded Password "+ encoder.encode(appUser.getPassword())); double encoding
        return User.withUsername(appUser.getEmail())
                .password(appUser.getPassword())
                .roles(appUser.getRole().name())
                .disabled(!appUser.isEnable())
                .build();



    }


    }

