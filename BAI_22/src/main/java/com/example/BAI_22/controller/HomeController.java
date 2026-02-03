package com.example.BAI_22.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller  // Lưu ý: Dùng @Controller, KHÔNG dùng @RestController
@RequestMapping("/home")
public class HomeController {

    @GetMapping
    public String index() {
        return "index"; // Trả về tên file index.html trong thư mục templates
    }
}