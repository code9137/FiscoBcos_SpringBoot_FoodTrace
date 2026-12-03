package com.example.foodtrace.mapper;

import com.example.foodtrace.Dao.FoodDao;
import com.example.foodtrace.Dao.UserDao;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.ArrayList;

@Mapper
public interface FoodMapper {

    @Insert("insert into food_tb(id,name,foodtype,quality,spec,other,updatetime,blocknum,blockhash) values(#{id},#{name},#{foodtype},#{quality},#{spec},#{other},#{updatetime},#{blocknum},#{blockhash})")
    int insert(FoodDao foodDao);

    @Select("select * from food_tb where id=#{id}")
    FoodDao select(int id);

    @Select("select * from food_tb")
    ArrayList<FoodDao> selectAll();
}
