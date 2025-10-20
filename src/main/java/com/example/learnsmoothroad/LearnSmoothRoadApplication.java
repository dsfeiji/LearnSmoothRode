package com.example.learnsmoothroad;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.example.learnsmoothroad.v1.mapper")
@SpringBootApplication
public class LearnSmoothRoadApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearnSmoothRoadApplication.class, args);
    }

}
