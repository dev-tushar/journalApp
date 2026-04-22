package com.devts.journalApp.controller;

import com.devts.journalApp.entity.User;
import com.devts.journalApp.service.UserEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserEntryService userEntryService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers() {
        List<User> allUserEntries = userEntryService.getAllUserEntries();

        if (allUserEntries != null && !allUserEntries.isEmpty()) {
            return new ResponseEntity<>(allUserEntries, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody User user) {
        userEntryService.saveNewAdmin(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

}
