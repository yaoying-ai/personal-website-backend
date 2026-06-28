package com.personalweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }

    @GetMapping("/resume")
    public String resume() {
        return "forward:/resume.html";
    }

    @GetMapping("/blog")
    public String blog() {
        return "forward:/blog.html";
    }

    @GetMapping("/portfolio")
    public String portfolio() {
        return "forward:/portfolio.html";
    }

    @GetMapping("/contact")
    public String contact() {
        return "forward:/contact.html";
    }
}
