package com.example.s_project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {
    @GetMapping("/hello")
    String  Sayhelloworld(){
        return "HelloWorld!";
    }
}
