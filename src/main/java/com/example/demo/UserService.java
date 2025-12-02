package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository; // 注入"遥控器"

    public User getUserInfo(String name) {
        // 1. 创建用户对象
        User user = new User(null, "尊贵的 VIP: " + name, 20, "vip@example.com");
        
        // 2. 【关键一步】写入数据库！
        // save 方法会返回保存后的对象（包含了数据库自动生成的 ID）
        return userRepository.save(user); 
    }
    // 新增：查
    public User getUserById(Long id) {
        // userRepository.findById(id) 是 Spring 自带的方法
        // .orElse(null) 的意思是：如果查到了就返回，查不到就返回 null
        return userRepository.findById(id).orElse(null);
    }
}