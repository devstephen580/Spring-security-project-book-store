package com.example.demo.config;

import com.example.demo.service.UserInfoServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// Marks this class as a Spring configuration class
@Configuration

// Enables method-level security annotations like:
// @PreAuthorize, @PostAuthorize, @Secured
@EnableMethodSecurity


// Enables Spring Security for the application
@EnableWebSecurity
public class Security {

  @Autowired
  private UserDetailsService userDetailsService;

  @Autowired
  private JWTFilter jwFilter;

  // Exposes a UserDetailsService bean to Spring
  /*
  @Bean
  public UserDetailsService userDetailsService(){

    // Creates first in-memory user with username "stephen"
    UserDetails userDetailsOne = User.withUsername("stephen")
        // Encrypts the password before storing it
        .password(passwordEncoder().encode("admin"))

        // Assigns ROLE_ADMIN to this user
        .roles("ADMIN")
        .build();

    // Creates second in-memory user with username "hannah"
    UserDetails userDetailsTwo = User.withUsername("hannah")
        // Password is also encrypted using BCrypt
        .password(passwordEncoder().encode("admin2"))

        // Assigns ROLE_USER to this user
        .roles("USER")
        .build();

    // Creates third in-memory user with username "emmanuel"
    UserDetails userDetailsThree = User.withUsername("emmanuel")
        // Same password as hannah but encrypted separately
        .password(passwordEncoder().encode("admin3"))
        .roles("USER")
        .build();

    // Stores all users in memory (not database)
    // Used mainly for learning, testing, or demos
    return new InMemoryUserDetailsManager(
        userDetailsOne,
        userDetailsTwo,
        userDetailsThree
    );
  }

   */


  // Defines the security filter chain (how requests are secured)
  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){

    // Disables CSRF protection (safe for stateless REST APIs)
    httpSecurity.csrf(csrfCustomizer -> csrfCustomizer.disable());

    // Defines authorization rules for HTTP requests
    httpSecurity.authorizeHttpRequests(request ->

        // Allows anyone to access this endpoint without authentication
        request.requestMatchers("/api/book-store/welcome", "/api/user-info/registeruser", "/api/user-info/login").permitAll()
//            .requestMatchers("/api/user-info/**").hasAllRoles("ADMIN")

            // Requires authentication for all other endpoints
            .anyRequest().authenticated()
    );


    // Enables HTTP Basic authentication (username + password via headers)
//    httpSecurity.httpBasic(Customizer.withDefaults());

    // Tells Spring Security NOT to create or use HTTP sessions
    // Each request must authenticate itself (stateless)
    httpSecurity.sessionManagement(session ->
        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    );

    httpSecurity.addFilterBefore(jwFilter, UsernamePasswordAuthenticationFilter.class);

    // Builds and returns the configured security filter chain
    return httpSecurity.build();
  }


  // Defines the password encoder bean used across the app
  @Bean
  PasswordEncoder passwordEncoder(){

    // BCrypt is secure and recommended for password hashing
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationProvider authenticationProvider(){
    DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
    daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

    return daoAuthenticationProvider;
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration){
    return authenticationConfiguration.getAuthenticationManager();
  }

}
