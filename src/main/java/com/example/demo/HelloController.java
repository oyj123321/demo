package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired; // 别忘了导包
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // 1. @Autowired：自动装配
    // 翻译：Spring，请你去内存里帮我找一个 UserService 的对象，并赋值给这个变量。
    // 你不需要写 = new UserService(); Spring 会帮你做。
    @Autowired
    private UserService userService;

    // 保留之前的 hello 接口...

    // 新增一个接口来测试 Service
    // 访问方式：http://localhost:8080/vip?name=你的名字
    @GetMapping("/vip")
    public User getVipUser(@RequestParam String name) {
        
        // 2. 直接调用注入进来的 Service 对象
        // Controller 变得非常清爽，只负责传话
        return userService.getUserInfo(name);
        
    }
    // 访问方式：http://localhost:8080/user?id=1
    @GetMapping("/user")
    public User findUser(@RequestParam Long id) {
        return userService.getUserById(id);
    }
}