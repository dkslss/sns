package com.iycom.sns.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    // /api/** 는 제외하고 나머지 경로를 index.html 로 forward (SPA 라우팅 지원)
    @GetMapping(value = {"/{path:^(?!api).*$}", "/**/{path:^(?!api).*$}"})
    public String forward() {
        return "forward:/index.html";
    }
}
