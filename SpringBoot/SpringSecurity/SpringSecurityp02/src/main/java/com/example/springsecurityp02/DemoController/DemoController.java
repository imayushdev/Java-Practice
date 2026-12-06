package com.example.springsecurityp02.DemoController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api")
//multiple users
//user 1
public class DemoController {
    @GetMapping("/public/hello")
    public Map<String,String> hello(){
        return Map.of("Logged in ","Anyone Can Access This ");
    }
  //user 2
    @GetMapping("/user/profile")
    public Map<String,String> profile(Principal principal){
        return Map.of("Message ",principal.getName());
    }

    //user 3
    @GetMapping("/admin/report")
    public Map<String,String> report(Principal principal){
        return Map.of("Report ","Only ADMIN can Access.");
    }






}
