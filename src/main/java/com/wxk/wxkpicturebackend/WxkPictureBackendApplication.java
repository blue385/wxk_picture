package com.wxk.wxkpicturebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.wxk.wxkpicturebackend.mapper")
public class WxkPictureBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(WxkPictureBackendApplication.class, args);
    }

}
