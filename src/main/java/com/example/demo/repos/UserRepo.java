package com.example.demo.repos;

import com.example.demo.entity.UserInfo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserInfo, Long> {
  Optional<UserInfo> findByUsername(String userName);
}
