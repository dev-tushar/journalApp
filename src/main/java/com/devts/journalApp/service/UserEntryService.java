package com.devts.journalApp.service;

import com.devts.journalApp.entity.User;
import com.devts.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.apache.juli.logging.LogFactory;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;


@Service
@Slf4j
public class UserEntryService {


    PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    private UserRepository userRepository;

    public boolean saveNewEntry(User userEntry) {
        try {
            userEntry.setPassword(passwordEncoder.encode(userEntry.getPassword()));
            userEntry.setRoles(Arrays.asList("USER"));
            userRepository.save(userEntry);
            return true;
        } catch (Exception e) {
            log.error("User not saved! Check for duplicate entry", e);
            return false;
        }
    }
    public void saveNewAdmin(User userEntry) {
        userEntry.setPassword(passwordEncoder.encode(userEntry.getPassword()));
        userEntry.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepository.save(userEntry);
    }

    public void saveEntry(User userEntry) {
        userRepository.save(userEntry);
    }

    public List<User> getAllUserEntries() {
        return userRepository.findAll();
    }

    public User getUserByUsername(String username) {
        return userRepository.findUserByUsername(username);
    }

    public void deleteUserById(ObjectId id) {
        userRepository.deleteById(id);
    }
}
