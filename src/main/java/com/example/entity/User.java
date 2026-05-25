package com.example.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import java.io.Serializable;

@RedisHash("user") // 指定Redis中存储的key前缀
public class User implements Serializable {
    @Id // 必须！Spring Data Redis Repository 识别主键用
    private Integer id;
    private String kk;

    // 必须有无参构造
    public User() {}

    public User(Integer id, String kk) {
        this.id = id;
        this.kk = kk;
    }

    // 必须有getter/setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getKk() { return kk; }
    public void setKk(String kk) { this.kk = kk; }

    @Override
    public String toString() {
        return "User{id=" + id + ", kk='" + kk + "'}";
    }
}