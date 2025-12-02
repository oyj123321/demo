package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
// 注意：删掉了 @AllArgsConstructor，因为我们要自己手写一个更符合业务的

@Entity
@Table(name = "users")
@Data                 // 继续用它帮我们生成 Getter/Setter
@NoArgsConstructor    // 继续用它帮我们生成无参构造 (JPA 必须)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String email;

    // --- 👇 这是我们要手动加回来的 👇 ---
    // 这里的目的是：只通过 3 个参数创建对象，ID 让它为空，等数据库自动填
    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }
}