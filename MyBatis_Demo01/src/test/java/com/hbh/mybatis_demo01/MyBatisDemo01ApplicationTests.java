package com.hbh.mybatis_demo01;

import com.hbh.mybatis_demo01.Mapper.UserMapper;
import com.hbh.mybatis_demo01.Pojo.User;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MyBatisDemo01ApplicationTests {
    @Autowired
    UserMapper userMapper;
    @Test
    public void testFindAll()
    {
        List<User> userList=userMapper.findAll();
        userList.forEach(System.out::println);
        System.out.println("我现在多加了一句输出语句");
        System.out.println("我现在又多输出了一句话");
    }
    @Test
    public void testDelete()
    {
        userMapper.deleteById(5);
    }
@Test
    public void testUpdate()
    {
        User user=new User(2,"hbh","20724","dd",8);
        userMapper.updateById(user);
    }
    @Test
    public void testSelect()
    {
      User user=userMapper.selectByUsernameAndPassword("hbh","20724");
        System.out.println(user);
    }
}
