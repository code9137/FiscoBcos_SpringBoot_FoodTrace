package com.example.foodtrace.mapper;

import com.example.foodtrace.Dao.MemberDao;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.ArrayList;

@Mapper
public interface MemberMapper {
    @Insert("insert into member_tb(useraddress,businesstype,blocknum,blockhash) values(#{useraddress},#{businesstype},#{blocknum},#{blockhash})")
    int insert(MemberDao memberDao);

    @Update("update member_tb set company=#{company},location=#{location},tel=#{tel},incharge=#{incharge},mainbusiness=#{mainbusiness},updatetime=#{updatetime} where useraddress=#{useraddress}")
    int update(MemberDao memberDao);

    @Select("select * from member_tb")
    ArrayList<MemberDao> select();


}
