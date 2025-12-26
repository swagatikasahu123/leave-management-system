package com.swagatika.leavemanagement.controller;

import com.swagatika.leavemanagement.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello! My Spring Boot app is working.";
    }

    @GetMapping("/employee")
    public Employee getEmployee() {
        Employee emp = new Employee();
        emp.setId(1L);
        emp.setName("Swagatika");
        emp.setEmail("swagatika@gmail.com");
        return emp;
    }
}
