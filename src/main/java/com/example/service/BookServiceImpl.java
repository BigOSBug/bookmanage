package com.example.service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.Demo5Application;
import com.example.dao.BookMapper;
import com.example.entity.Book;
import com.example.entity.EBook;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;

@Service
@MapperScan("com.example.dao")
@SpringBootApplication
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService{
//    public static void main(String[] args){
//        SpringApplication.run(Demo5Application.class,args);
//    }
}
