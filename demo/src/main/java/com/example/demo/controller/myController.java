package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class myController {

    @GetMapping("/hello")
    public String hello(){
        return "hello! this is a demo";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/info")
    public String getInfo(){
        return "jenkins + git + docker CI/CD";
    }
}
