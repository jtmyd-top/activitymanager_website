package com.example.demo.service;


import com.example.demo.entity.Activity;
import com.example.demo.entity.Registration;
import com.example.demo.repository.ActivityRepository;
import com.example.demo.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

/**
 * @Date 1/15/2026  7:44 PM
 * @Version 1.0
 */
@Component
public class DataInit implements CommandLineRunner {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. 创建活动：Spring Boot 开发者大会 (即将满员)
        Activity act1 = new Activity();
        act1.setTitle("Spring Boot 2026 全球开发者大会");
        act1.setDescription("年度最受期待的技术盛宴，探讨 Spring Boot 3.x 新特性、云原生架构以及 AI 整合实践。含午餐与精美周边。");
        act1.setDate(LocalDate.now().plusDays(15));
        act1.setMaxPeople(5); // 故意设小一点，方便测试满员
        activityRepository.save(act1);

        // 模拟几个人报名 act1
        createRegistration("张三", "zhangsan@example.com", act1);
        createRegistration("李四", "lisi@test.com", act1);
        createRegistration("Alice", "alice@tech.com", act1);
        createRegistration("Bob", "bob@tech.com", act1);

        // 2. 创建活动：周末户外徒步 (名额充足)
        Activity act2 = new Activity();
        act2.setTitle("城市逃离计划：西山国家森林公园徒步");
        act2.setDescription("全程 10km，难度中等。呼吸新鲜空气，结交新朋友。请自备登山杖和水。");
        act2.setDate(LocalDate.now().plusDays(3));
        act2.setMaxPeople(20);
        activityRepository.save(act2);

        // 模拟1人报名 act2
        createRegistration("户外达人", "hiker@nature.com", act2);

        // 3. 创建活动：线上公开课 (已结束/过去的时间)
        Activity act3 = new Activity();
        act3.setTitle("【回放】Java 并发编程高阶实战");
        act3.setDescription("深入理解 JUC 核心原理，锁机制与线程池最佳实践。");
        act3.setDate(LocalDate.now().minusDays(5)); // 过去的时间
        act3.setMaxPeople(100);
        activityRepository.save(act3);
    }

    private void createRegistration(String name, String email, Activity activity) {
        Registration reg = new Registration();
        reg.setParticipantName(name);
        reg.setEmail(email);
        reg.setPhone("13800138000");
        reg.setActivity(activity);
        registrationRepository.save(reg);
    }
}
