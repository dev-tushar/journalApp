package com.devts.journalApp.controller;

import com.devts.journalApp.entity.User;
import com.devts.journalApp.service.UserEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    UserEntryService userService;

    @GetMapping("/health-check")
    public String getHealth()
    {
        return "Health is fine";
    }

    @PostMapping("/create-user")
    public User createUser(@RequestBody User user) {
        userService.saveNewEntry(user);
        return user;

    }
}
