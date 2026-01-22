package com.example.cityServe;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/hey")
    public String hello(){
        return "Hello World";
    }
}