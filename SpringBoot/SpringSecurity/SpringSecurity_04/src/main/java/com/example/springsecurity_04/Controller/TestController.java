package com.example.springsecurity_04.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/profile")
    Map<String,String> profile(Principal principal){
        System.out.println("User Details : "+ principal.getName());
        return Map.of("loggedInUser:" ,principal.getName(), "authentication:","httpSession");
    }
    @GetMapping("/admin")
    Map<String,String> report(Principal principal){
        return Map.of("report" ,"Access by Admin");
    }

}
