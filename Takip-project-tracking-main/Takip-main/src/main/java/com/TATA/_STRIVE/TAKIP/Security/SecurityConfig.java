package com.TATA._STRIVE.TAKIP.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity // allows @PreAuthorize in controllers
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/manager/Mfetch").permitAll()
                       // .requestMatchers("/employees/**").hasAnyRole("CEO", "MANAGER")//inorder to permmit everything inemployee table for manager and ceo
                        .anyRequest().authenticated()
                )
                .httpBasic(basic -> {}); // 👈 use lambda, not just .httpBasic()
// enables Basic Auth (Postman)

        return http.build();
    }
    @Bean
    public UserDetailsService users()
    {
        UserDetails ceo = User.withUsername("ceo")
                .password("{noop}globalhost") // {noop} means plain text (no encoding, only for testing!)
                .roles("CEO") // this becomes ROLE_CEO
                .build();
        UserDetails manager = User.withUsername("manager")
                .password("{noop}localhost")
                .roles("MANAGER") // ROLE_MANAGER
                .build();
        UserDetails employee = User.withUsername("employee")
                .password("{noop}emplogin")
                .roles("EMPLOYEE") // ROLE_MANAGER
                .build();
        UserDetails client = User.withUsername("client")
                .password("{noop}emplogin")
                .roles("CLIENT") // ROLE_MANAGER
                .build();


        return new InMemoryUserDetailsManager(ceo,manager,employee,client);

    }
}

