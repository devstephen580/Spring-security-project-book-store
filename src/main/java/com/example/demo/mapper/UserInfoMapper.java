package com.example.demo.mapper;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.UserInfo;
import lombok.Data;

@Data
public class UserInfoMapper {

  public static UserDto toDto (UserInfo userInfo){
    UserDto userDto = new UserDto(userInfo.getId(), userInfo.getUsername(), userInfo.getPassword(), userInfo.getRoles());
    return userDto;
  }

  public static UserInfo toEntity (UserDto userDto){
    UserInfo userInfo = new UserInfo(userDto.getId(), userDto.getUsername(), userDto.getPassword(), userDto.getRoles());
    return userInfo;
  }
}
