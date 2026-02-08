package com.example.demo.controller;

import com.example.demo.dto.UserDto;
import com.example.demo.service.UserInfoServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user-info")
public class UserInfoController {

  private UserInfoServiceImpl userInfoService;

  public UserInfoController(UserInfoServiceImpl userInfoService) {
    this.userInfoService = userInfoService;
  }

  @PostMapping("/registeruser")
  public ResponseEntity<String> createUser(@RequestBody UserDto userDto){
    UserDto user = userInfoService.createUser(userDto);
    return new ResponseEntity<>("User " + user.getUsername() + " was created successfully.", HttpStatus.CREATED);
  }

  @PostMapping("/login")
  public ResponseEntity<String> getUserInfo(@RequestBody UserDto userDto){
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();

    System.out.println("Logged-in user: " + auth.getName());
    System.out.println("Authorities: " + auth.getAuthorities());



    String token = userInfoService.getUserInfo(userDto);
    return ResponseEntity.ok(token);
  }
}
