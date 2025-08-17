package com.varun.SpringSecurity.controllers;

import com.varun.SpringSecurity.models.User;
import com.varun.SpringSecurity.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("users")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @PostMapping("register_user")
    public User createUser(@RequestBody User user) {
        userService.createUser(user);
        return userService.getUserById(user.getId());
    }

}
