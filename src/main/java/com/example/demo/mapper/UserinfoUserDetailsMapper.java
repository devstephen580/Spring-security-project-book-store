package com.example.demo.mapper;

import com.example.demo.entity.UserInfo;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserinfoUserDetailsMapper implements UserDetails {

  private String password;
  private String username;

  //Manages the roles
  private List<GrantedAuthority> grantedAuthorities;

  public UserinfoUserDetailsMapper(UserInfo userInfo) {
    this.password = userInfo.getPassword();
    this.username = userInfo.getUsername();
      this.grantedAuthorities = Arrays.stream(userInfo.getRoles()
                                      .split(","))

                                      // .map(SimpleGrantedAuthority::new)
                                      .map(role -> new SimpleGrantedAuthority(role.trim()))

          .collect(Collectors.toList());

    System.out.println("==== USER DETAILS DEBUG ====");
    System.out.println("Username: " + userInfo.getUsername());
    System.out.println("DB roles: " + userInfo.getRoles());
  }

  @Override //Roles management method
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return grantedAuthorities;
  }

  @Override
  public @Nullable String getPassword() {
    return password;
  }

  @Override
  public String getUsername() {
    return username;
  }

  @Override
  public boolean isAccountNonExpired() {
    return UserDetails.super.isAccountNonExpired();
  }

  @Override
  public boolean isAccountNonLocked() {
    return UserDetails.super.isAccountNonLocked();
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return UserDetails.super.isCredentialsNonExpired();
  }

  @Override
  public boolean isEnabled() {
    return UserDetails.super.isEnabled();
  }
}
