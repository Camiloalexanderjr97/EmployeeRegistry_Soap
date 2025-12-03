package com.example.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan({
    "com.example.soap.infrastructure.soap.endpoint",
    "com.example.soap.application.service",
    "com.example.soap.infrastructure.soap.mapper"
})
@EnableJpaRepositories("com.example.soap.infrastructure.persistence.jpa")
@EntityScan("com.example.soap.domain.model")
public class SoapApplication {

    public static void main(String[] args) {
        SpringApplication.run(SoapApplication.class, args);
    }
}
