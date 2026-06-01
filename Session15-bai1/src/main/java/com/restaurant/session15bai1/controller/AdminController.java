package com.restaurant.session15bai1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    public String home() {
        return "Chao mung den trang chu ";
    }

    @GetMapping("/public/products")
    public String getPublicProducts() {
        return "Danh sach san pham ";
    }

    @GetMapping("/admin/orders")
    public String getOrders() {
        return "Danh sach full don chi danh cho ADMIN";
    }

    @GetMapping("/user/profile")
    public String userProfile() {
        return "Trang thong tin nguoi dung";
    }
}