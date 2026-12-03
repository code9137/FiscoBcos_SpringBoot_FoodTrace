package com.example.foodtrace.mapper;

import com.example.foodtrace.Dao.UserDao;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    /**
     * 添加操作，返回新增元素的 ID
     *
     * @param userDao
     */
    @Insert("insert into user_tb(username,password,address,role) values(#{username},#{password},#{address},#{role})")
    int insert(UserDao userDao);

    /**
     * 更新操作
     *
     * @param userDao
     * @return 受影响的行数
     */
    @Update("update person set password=#{password} where username=#{username}")
    Long update(UserDao userDao);


    @Select("select * from user_tb where username=#{username}")
    UserDao select(String username);

}
