package org.csu.service.impl;

import org.csu.dao.UserMapper;
import org.csu.pojo.User;
import org.csu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(User user) {
        return userMapper.login(user.getEmail(), user.getPassword());
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }
}