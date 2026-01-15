package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

/**
 * @Date 1/15/2026  7:25 PM
 * @Version 1.0
 */

@Entity
@Data
public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;       // 活动标题
    private String description; // 活动描述
    private LocalDate date;     // 活动日期
    private Integer maxPeople;  // 最大人数限制

    // 一对多关系：一个活动有多个报名
    @OneToMany(mappedBy = "activity", cascade = CascadeType.ALL)
    private List<Registration> registrations;

    // 辅助方法：计算当前剩余名额
    public int getRemainingSpots() {
        return maxPeople - (registrations == null ? 0 : registrations.size());
    }
}
