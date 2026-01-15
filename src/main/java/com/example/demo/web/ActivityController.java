package com.example.demo.web;

import com.example.demo.entity.Activity;
import com.example.demo.entity.Registration;
import com.example.demo.repository.ActivityRepository;
import com.example.demo.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * @Date 1/15/2026  7:30 PM
 * @Version 1.0
 */

@Controller
public class ActivityController {
    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    // 1. 首页：活动列表
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("activities", activityRepository.findAll());
        return "index";
    }

    // 2. 管理页：发布活动表单
    @GetMapping("/admin/create")
    public String createActivityForm(Model model) {
        model.addAttribute("activity", new Activity());
        return "create_activity";
    }

    // 3. 处理活动发布
    @PostMapping("/admin/create")
    public String saveActivity(@ModelAttribute Activity activity) {
        activityRepository.save(activity);
        return "redirect:/";
    }

    // 4. 活动详情与报名页
    @GetMapping("/activity/{id}")
    public String activityDetail(@PathVariable Long id, Model model) {
        Activity activity = activityRepository.findById(id).orElseThrow();
        model.addAttribute("activity", activity);
        model.addAttribute("registration", new Registration()); // 用于绑定表单
        return "detail";
    }

    // 5. 处理报名提交
    @PostMapping("/activity/{id}/register")
    public String register(@PathVariable Long id, @ModelAttribute Registration registration, Model model) {
        Activity activity = activityRepository.findById(id).orElseThrow();

        // 简单校验人数
        if(activity.getRemainingSpots() <= 0) {
            model.addAttribute("error", "报名人数已满！");
            model.addAttribute("activity", activity);
            return "detail";
        }

        registration.setActivity(activity);
        registrationRepository.save(registration);
        return "redirect:/activity/" + id + "?success";
    }
}
