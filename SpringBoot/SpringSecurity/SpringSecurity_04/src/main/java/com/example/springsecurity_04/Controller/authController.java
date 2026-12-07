package com.example.springsecurity_04.Controller;

import com.example.springsecurity_04.entity.AppUser;
import com.example.springsecurity_04.entity.Role;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.example.springsecurity_04.repo.AppUserRepo;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class authController {

    private final AppUserRepo repo;
    private final PasswordEncoder encoder;

    public authController(AppUserRepo repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String,String> register(@RequestBody RegisterRequest request)
    {
        String email = request.email.toLowerCase();

        if(repo.existsByEmail(email))
        {
            System.out.println("Email Already Exists");
            throw new IllegalArgumentException("User Already Exists");
        }
        AppUser user = new AppUser();
        user.setName(request.name());
        user.setEmail(email);
        user.setPassword(encoder.encode(request.Password()));
        user.setRole(Role.USER);
        repo.save(user);
        return Map.of("Message ","Registration Successful","email ",email);
    }


        public record  RegisterRequest(
        String name,
        String email,
        String Password
        )
        {

        }

}
