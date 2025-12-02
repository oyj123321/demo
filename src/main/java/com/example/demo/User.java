package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
// --- Lombok 注解开始 ---
@Data                 // 自动生成 Getter, Setter, toString, equals, hashCode
@NoArgsConstructor    // 自动生成无参构造方法 (JPA 必须要有)
@AllArgsConstructor   // 自动生成全参构造方法 (方便我们需要 new 的时候用)
// --- Lombok 注解结束 ---
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String email;
    
    // 下面什么都不用写了！Spring 依然能读到 getName()，因为 Lombok 替你写了。
}