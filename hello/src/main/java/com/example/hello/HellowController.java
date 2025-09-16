package com.example.hello;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HellowController {
    @RequestMapping("/hello")
    public String requestMethodName(@RequestParam String param) {
        return new String();
    }
    
    public String abc()
    {
        return"hello world";

    }

}
