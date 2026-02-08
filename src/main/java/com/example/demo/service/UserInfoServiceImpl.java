package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.UserInfo;
import com.example.demo.mapper.UserInfoMapper;
import com.example.demo.repos.UserRepo;
import java.util.Optional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserInfoServiceImpl implements UserService {

  private UserRepo userRepo;
  private PasswordEncoder passwordEncoder;
  private AuthenticationManager authenticationManager;
  private JWTService jwtService;



  public UserInfoServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder,
      AuthenticationManager authenticationManager, JWTService jwtService) {
    this.userRepo = userRepo;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
  }

  @Override
  public Optional<UserInfo> findUser(String userName) {

    return userRepo.findByUsername(userName);
  }

  @Override
  public UserDto createUser(UserDto userDto) {
    UserInfo newUser = new UserInfo(userDto.getId(), userDto.getUsername(),
        passwordEncoder.encode(userDto.getPassword()), userDto.getRoles());
    userRepo.save(newUser);
    return UserInfoMapper.toDto(newUser);
  }

  @Override
  public String getUserInfo(UserDto userDto) {
    Authentication authenticate = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(userDto.getUsername(), userDto.getPassword()));

    if (authenticate.isAuthenticated()) {
      return jwtService.generateToken(userDto.getUsername());
    }
    return "Authentication of login credentials failed.";
  }


}
