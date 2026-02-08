package com.example.demo.service;

import com.example.demo.entity.UserInfo;
import com.example.demo.mapper.UserinfoUserDetailsMapper;
import com.example.demo.repos.UserRepo;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserInfoUserDetailServiceImpl implements UserDetailsService {

  @Autowired
  private UserRepo userRepo;


  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Optional<UserInfo> userInfo = userRepo.findByUsername(username);

    return userInfo.map(UserinfoUserDetailsMapper::new)
                    .orElseThrow(() -> new UsernameNotFoundException("User " + username + " not found"));
  }
}
