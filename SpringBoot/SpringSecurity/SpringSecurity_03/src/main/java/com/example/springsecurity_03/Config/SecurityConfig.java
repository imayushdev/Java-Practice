package com.example.springsecurity_03.Config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    //added filter with some rules
    //every http request will go through it

@Bean
SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception{
    return http
            .csrf(csrf->csrf.disable())
            .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth->auth.requestMatchers("/api/public/**").permitAll()
                    .requestMatchers("/api/admin/**").hasRole("ADMIN")
                    .anyRequest().authenticated())
            .httpBasic(Customizer.withDefaults()).build();


}



    /*
    step 1 load user inMemory of java (no db currently )
    who loads -> UserDetailService Class Loads
    step 2 Encode Password
    Who Verifies -> Password Encoder an interface <verifies row pass against stored hash>
    step 3 Hold User Details
    UserDetails interface  -> user implements UserDetails
    step 4 Set Roles
    step 5 Store in Memory.
     */


    @Bean
    UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails student = User.withUsername("student")
                .password(encoder.encode("student123"))
                .roles("USER")
                .build();

        UserDetails admin = User.withUsername("admin")
                .password(encoder.encode("admin123"))
                .roles("ADMIN")
                .build();


        return new InMemoryUserDetailsManager(student,admin);


        }

        //password encoder has many implementation so told here that use this implementation
     @Bean                                                        //registered in ioc
     PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
        }

    }


