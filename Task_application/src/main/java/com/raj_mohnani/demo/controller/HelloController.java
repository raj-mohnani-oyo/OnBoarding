package com.raj_mohnani.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController //it mean that you can have method in here in this class whcih map 
// to URL request where you can have request mapped to a particular method
//so that this method executes when the user makes a request to that URL
public class HelloController {

    @RequestMapping("/hello")
    public String sayHi()
    {
        return "hi";
    }
}
