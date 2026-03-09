package com.example.studentregistration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.studentregistration.repository")
public class StudentCourseRegistrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentCourseRegistrationApplication.class, args);
    }
}

