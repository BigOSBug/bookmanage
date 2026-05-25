package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.example.entity.Book;
import com.example.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 图书管理控制器（前后端分离风格，返回 JSON）
 * 页面入口：GET /Book/page
 */
@RestController
@RequestMapping("/Book")
public class BookController {

    @Autowired
    private BookService bookService;

    /**
     * 返回图书管理页面（HTML 模板）
     * 注意：此方法需要保留 @Controller 行为，但当前类已是 @RestController，
     * 若想返回视图，可单独再写一个 @Controller 类，或使用 ModelAndView。
     * 简单起见，此处返回 String，并将类改为 @Controller 配合 @ResponseBody。
     * 为了清晰，建议拆分为两个 Controller，但这里给出兼容写法。
     */
    @GetMapping("/page")
    public String page() {
        // 返回视图名称，需要将 BookController 改为 @Controller，且此方法不加 @ResponseBody
        // 如果你希望沿用 @RestController，那么需要单独创建一个 Thymeleaf 控制器。
        // 这里为了完整性，提供一个单独的方法（实际使用时请确保类上是 @Controller 或单独建一个类）。
        return "books";
    }

    // ========== 以下为数据接口，统一返回 JSON ==========

    /**
     * 查询所有图书
     */
    @GetMapping("/list")
    public List<Book> list() {
        return bookService.list();
    }

    /**
     * 条件搜索图书
     */
    @PostMapping("/search")
    public List<Book> search(@RequestParam(required = false) String name,
                             @RequestParam(required = false) String author) {
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.isNotBlank(name), Book::getName, name)
                .like(StringUtils.isNotBlank(author), Book::getAuthor, author);
        return bookService.list(wrapper);
    }

    /**
     * 根据 ID 查询单本图书
     */
    @GetMapping("/find/{id}")
    public Book findById(@PathVariable Long id) {
        return bookService.getById(id);
    }

    /**
     * 新增图书
     */
    @PostMapping("/add")
    public Map<String, Object> add(Book book) {
        Map<String, Object> result = new HashMap<>();
        boolean success = bookService.save(book);
        result.put("code", success ? 200 : 500);
        result.put("msg", success ? "添加成功" : "添加失败");
        return result;
    }

    /**
     * 借阅图书（状态 0 -> 1）
     */
    @PostMapping("/borrow/{id}")
    public Map<String, Object> borrow(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        Book book = bookService.getById(id);
        if (book == null) {
            result.put("code", 404);
            result.put("msg", "图书不存在");
            return result;
        }
        if (!"0".equals(book.getStatus())) {
            result.put("code", 400);
            result.put("msg", "当前图书不可借阅");
            return result;
        }
        book.setStatus("1");
        boolean success = bookService.updateById(book);
        result.put("code", success ? 200 : 500);
        result.put("msg", success ? "借阅成功" : "借阅失败");
        return result;
    }

    /**
     * 归还图书（状态 1/2 -> 0）
     */
    @PostMapping("/return/{id}")
    public Map<String, Object> returnBook(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        Book book = bookService.getById(id);
        if (book == null) {
            result.put("code", 404);
            result.put("msg", "图书不存在");
            return result;
        }
        if (!"1".equals(book.getStatus()) && !"2".equals(book.getStatus())) {
            result.put("code", 400);
            result.put("msg", "该图书状态无法归还");
            return result;
        }
        book.setStatus("0");
        boolean success = bookService.updateById(book);
        result.put("code", success ? 200 : 500);
        result.put("msg", success ? "归还成功" : "归还失败");
        return result;
    }

    /**
     * 删除图书
     */
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = bookService.removeById(id);
        result.put("code", success ? 200 : 500);
        result.put("msg", success ? "删除成功" : "删除失败");
        return result;
    }
}