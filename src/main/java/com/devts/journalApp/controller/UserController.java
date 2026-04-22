package com.devts.journalApp.controller;

import com.devts.journalApp.apiResponse.WhetherResponse;
import com.devts.journalApp.entity.User;
import com.devts.journalApp.repository.UserRepository;
import com.devts.journalApp.service.UserEntryService;
import com.devts.journalApp.service.WhetherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserEntryService userService;

    @Autowired
    private UserRepository userRepository;

    static final PasswordEncoder passwordEncoder= new BCryptPasswordEncoder();
    @Autowired
    private WhetherService whetherService;


    @GetMapping("/username/{u}")
    public User getUserByUsername(@PathVariable String u) {
        return userService.getUserByUsername(u);
    }


    @PutMapping()
    public ResponseEntity<?> updateUser(@RequestBody User updatedUser) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userById = userService.getUserByUsername(username);
            userById.setUsername(updatedUser.getUsername());
            userById.setPassword(updatedUser.getPassword());
            userService.saveNewEntry(userById);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @DeleteMapping()
    public ResponseEntity<?> deleteUser(@RequestBody User updatedUser) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        userRepository.deleteByUsername(username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @GetMapping("/greetings")
    public ResponseEntity<?> greetUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        WhetherResponse whetherResponse = whetherService.getWhether("Mumbai");
        Integer feelsLike = whetherResponse.getCurrent().getFeelslike();
        return new ResponseEntity<>("Hello! "+username +", Today, whether feels like: "+ feelsLike + " degree Celsius in your city",HttpStatus.OK);

    }





}
