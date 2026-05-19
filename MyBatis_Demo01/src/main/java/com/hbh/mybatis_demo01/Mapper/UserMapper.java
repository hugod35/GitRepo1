package com.hbh.mybatis_demo01.Mapper;

import com.hbh.mybatis_demo01.Pojo.User;
import org.apache.ibatis.annotations.*;
import org.springframework.context.annotation.Primary;

import java.util.List;

@Mapper
public interface UserMapper {
    //@Select("select * from user ")
    public List<User> findAll();
    //@Delete("delete from user where id=#{id}")
    public void deleteById(Integer id);
    @Update("update user set username=#{username},password=#{password},name=#{name} ,age=#{age} where id=#{id}")
    public void updateById(User user);
    @Select("select * from user where username=#{username} and password=#{password}")
    public User selectByUsernameAndPassword(@Param("username") String username,@Param("password") String password);
}
