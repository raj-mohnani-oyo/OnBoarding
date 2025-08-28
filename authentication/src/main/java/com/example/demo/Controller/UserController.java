package com.example.demo.Controller;

import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    // Only ADMIN can add users
    @PostMapping("/admin/addUser")
    public User addUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    // USER or ADMIN can access their own email
    @GetMapping("/user/email")
    public String getUserEmail(Principal principal) {
        return principal.getName();
    }

    // ADMIN can also check their email
    @GetMapping("/admin/email")
    public String getAdminEmail(Principal principal) {
        return principal.getName();
    }
}
