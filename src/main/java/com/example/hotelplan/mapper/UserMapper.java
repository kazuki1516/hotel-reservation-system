package com.example.hotelplan.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import com.example.hotelplan.entity.User;

@Mapper
public interface UserMapper {

  @Select("select user_id, email, password from users where email = #{email}")
  User selectUserByEmail(String email);

  @Insert("insert into users (email,password) values (#{email}, #{password})")
  @Options(useGeneratedKeys = true, keyProperty = "userId")
  void insertUser(User user);
}
