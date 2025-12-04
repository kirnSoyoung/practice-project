package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")    // 사용자가 웹사이트 루트 경로로 접속시 이 메서드 실행
    public String home() {
        return "hello";
    }
}