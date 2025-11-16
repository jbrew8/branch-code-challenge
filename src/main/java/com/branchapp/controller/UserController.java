package com.branchapp.controller;

import com.branchapp.model.User;
import com.branchapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(final UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user/{username}")
    public User getUser(@PathVariable("username") String username) {
        return userService.getUser(username);
    }
}
