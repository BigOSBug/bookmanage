package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    /**
     * 图书管理页面入口
     */
    @GetMapping("/books")
    public String booksPage() {
        return "books";  // 对应 src/main/resources/templates/books.html
    }
}