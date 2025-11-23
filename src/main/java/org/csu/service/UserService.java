package org.csu.service;

import org.csu.pojo.User;

public interface UserService {
    /**
     * 用户登录
     * @param user 用户对象
     * @return 登录成功的用户信息
     */
    User login(User user);
    
    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户信息
     */
    User findById(Integer id);
}