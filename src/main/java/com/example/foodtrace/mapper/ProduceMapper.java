package com.example.foodtrace.mapper;


import com.example.foodtrace.Dao.ProduceDao;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.ArrayList;

@Mapper
public interface ProduceMapper {
    @Insert("insert into produce_tb (orderno,produceno,ordertype,foodid,price,num,updatetime,createuser,blocknum,blockhash) values(#{orderno},#{produceno},#{ordertype},#{foodid},#{price},#{num},#{updatetime},#{createuser},#{blocknum},#{blockhash})")
    int insert(ProduceDao produceDao);

    @Select("select * from produce_tb where producenp=#{produceno}")
    ProduceDao select(int produceno);

    @Select("select * from produce_tb")
    ArrayList<ProduceDao> selectAll();
}
