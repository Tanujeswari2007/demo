package com.klu.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.klu.model.Student;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private final ApplicationContext context;

    public DemoApplication(ApplicationContext context) {
        this.context = context;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Student student = context.getBean(Student.class);
        student.display();
    }
}