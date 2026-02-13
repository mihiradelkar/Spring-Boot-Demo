package com.mihir.hello.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Value("${user.name}")
    private String name;

    @Value("${spring.application.name}")
    private String appName;

//    @RequestMapping(value = "/", method = RequestMethod.GET)
    @GetMapping("/healthz")
    public String healthz() {
        return appName + " running...";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello " + name;
    }
}
