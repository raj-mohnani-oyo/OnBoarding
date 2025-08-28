package com.example.demo.Resource;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldResource {

    @GetMapping("/")
    public String helloWorld(Authentication authentication) {
        System.out.println("raj");  // just to see that method is hit

        if (authentication != null) {
            System.out.println("User: " + authentication.getName());
            System.out.println("Roles: " + authentication.getAuthorities());
        } else {
            System.out.println("No authentication found!");
        }

        return "hello world";
    }
}
