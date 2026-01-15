package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

/**
 * @Date 1/15/2026  7:26 PM
 * @Version 1.0
 */

@Entity
@Data
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String participantName;  // 报名人姓名
    private String email;            // 联系邮箱
    private String phone;            // 手机号

    @ManyToOne
    @JoinColumn(name = "activity_id")
    private Activity activity;
}
