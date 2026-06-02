package com.adhiandjava.configuration;

import com.adhiandjava.filter.JwtFilter;
import com.adhiandjava.service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    UserAuthService userAuthService;

    @Autowired
    JwtFilter jwtFilter;

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

 // ✅ बरोबर - setter method वापरा
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userAuthService); // ← हे वापरा
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // AuthenticationManager - login ke liye
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authenticationProvider(authenticationProvider());

        http.csrf(csrf -> csrf.disable());

        
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.authorizeHttpRequests(auth -> {
            // Public endpoints
            auth.requestMatchers("/userRegister", "/login").permitAll();

            // ADMIN only
            auth.requestMatchers(
                    "/student/info/all",
                    "/student/info/**",
                    "/student/info/update/**",
                    "/student/info/delete/**"
            ).hasRole("ADMIN");

            // USER only
            auth.requestMatchers("/student/info/register").hasAnyRole("ADMIN", "USER");

            auth.anyRequest().authenticated();
        });

        // JWT filter add- UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
