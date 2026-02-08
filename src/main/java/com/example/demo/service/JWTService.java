package com.example.demo.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface JWTService {
  public String generateToken (String username);

  String extractUsername (String username);

  boolean isValidated(String jwtToken, UserDetails userDetails);
}
