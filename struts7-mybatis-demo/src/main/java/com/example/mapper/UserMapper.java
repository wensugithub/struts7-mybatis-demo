package com.example.mapper;

import com.example.model.User;
import java.util.List;

public interface UserMapper {
    
    // a 根据ID查询用户
    User getUserById(Long id);
    
    // a 查询所有用户
    List<User> getAllUsers();
    
    // a 插入用户
    int insertUser(User user);
    
    // a 更新用户
    int updateUser(User user);
    
    // a 删除用户
    int deleteUser(Long id);
    
    // a 根据姓名查询用户
    List<User> getUserByName(String name);
    
    // a 获取用户数量
    int getUserCount();
    
    // a 创建用户表（初始化用）
    void createUserTable();
    
    // a 插入示例数据（初始化用）
    void insertSampleData();
    
    // 删除所有用户（初始化用）
    int deleteAllUsers();
}