package com.shoponline.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "com.shoponline.demo",
        "com.springweb.demo.security",
        "com.controller",
        "com.service",
        "com.exception",
        "com.logging",
        "com.audit",
        "config"
})
@EntityScan(basePackages = "com.model")
@EnableJpaRepositories(basePackages = "com.repository")
@EnableAspectJAutoProxy
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
