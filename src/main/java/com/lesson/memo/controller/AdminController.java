
package com.lesson.memo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lesson.memo.model.Admin;
import com.lesson.memo.repository.AdminRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 登録画面を表示
    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin/signup";
    }

    // 管理者を登録
    @PostMapping("/signup")
    public String signup(@ModelAttribute Admin admin) {

        // パスワードをハッシュ化
        admin.setPassword(
            passwordEncoder.encode(admin.getPassword())
        );

        // データベースに保存
        adminRepository.save(admin);

        // ログイン画面へ遷移
        return "redirect:/admin/signin";
    }

    // ログイン画面を表示
    @GetMapping("/signin")
    public String signinForm() {
        return "admin/signin";
    }
}
