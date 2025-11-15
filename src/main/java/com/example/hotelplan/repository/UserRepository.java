package com.example.hotelplan.repository;

import org.springframework.stereotype.Repository;

import com.example.hotelplan.entity.User;
import com.example.hotelplan.mapper.UserMapper;

@Repository
public class UserRepository {
  private final UserMapper userMapper;

  public UserRepository(UserMapper userMapper) {
    this.userMapper = userMapper;
  }

  public User selectUserByEmail(String email) {
    return userMapper.selectUserByEmail(email);
  }

  public void insertUser(User user) {
    userMapper.insertUser(user);
  }
}
