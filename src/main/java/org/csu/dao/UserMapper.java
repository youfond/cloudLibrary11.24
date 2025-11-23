package org.csu.dao;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.csu.pojo.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper {
    
    /**
     * 用户登录验证
     * @param email 用户邮箱（账号）
     * @param password 用户密码
     * @return 用户信息
     */
    @Select("SELECT * FROM user WHERE email = #{email} AND password = #{password} AND status = '1'")
    User login(@Param("email") String email, @Param("password") String password);

    /**
     * 根据邮箱查询用户
     * @param email 用户邮箱
     * @return 用户信息
     */
    @Select("SELECT * FROM user WHERE email = #{email}")
    User findByEmail(String email);

    /**
     * 根据用户ID查询用户
     * @param id 用户ID
     * @return 用户信息
     */
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Integer id);
}