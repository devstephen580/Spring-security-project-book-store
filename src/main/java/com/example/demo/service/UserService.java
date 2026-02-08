package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.UserInfo;
import java.util.Optional;

public interface UserService {
  Optional<UserInfo> findUser(String userName);

  public UserDto createUser (UserDto userInfo);

  public String getUserInfo(UserDto userDto);
}
