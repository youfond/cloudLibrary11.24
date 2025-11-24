package org.csu.dao;

import org.csu.pojo.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper {
    User login(String email, String password);
    User findByEmail(String email);
    User findById(Integer id);
}