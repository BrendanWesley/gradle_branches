package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class Hello {
    @GetMapping("/hello")
    Public String hello(){
        return "HELLO MOON AND WORLD"
    }
	


}
