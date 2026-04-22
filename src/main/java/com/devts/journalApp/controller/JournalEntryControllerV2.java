package com.devts.journalApp.controller;

import com.devts.journalApp.entity.JournalEntry;
import com.devts.journalApp.entity.User;
import com.devts.journalApp.service.JournalEntryService;
import com.devts.journalApp.service.UserEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserEntryService userEntryService;


//    @GetMapping
//    public ResponseEntity<List<JournalEntry>> getAllJournals() {
//        List<JournalEntry> allJournalEntries = journalEntryService.getAllJournalEntries();
//        if(allJournalEntries!=null && !allJournalEntries.isEmpty())
//            return new ResponseEntity<>(allJournalEntries, HttpStatus.OK);
//        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//
//    }

    @GetMapping()
    public ResponseEntity<List<JournalEntry>> getAllJournalsOfUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userEntryService.getUserByUsername(username);
        List<JournalEntry> allJournalEntries = user.getUserJournalEntries();
        if(allJournalEntries!=null && !allJournalEntries.isEmpty())
            return new ResponseEntity<>(allJournalEntries, HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @Transactional
    @PostMapping()
    public ResponseEntity<JournalEntry> postJournalOfUser(@RequestBody JournalEntry entry) {
        try {
            entry.setDate(LocalDateTime.now());
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userEntryService.getUserByUsername(username);
            JournalEntry savedJournalEntry = journalEntryService.saveEntry(entry);
            user.getUserJournalEntries().add(savedJournalEntry);
            userEntryService.saveEntry(user);
            return new ResponseEntity<>(entry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournalById(@PathVariable ObjectId myId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<JournalEntry> journalById = journalEntryService.getJournalById(myId);
        if(journalById.isPresent())
        {
            User user = userEntryService.getUserByUsername(username);
            List<JournalEntry> collect = user.getUserJournalEntries().stream().filter(x -> x.getId().equals(myId)).toList();
            if(!collect.isEmpty()) {
                return new ResponseEntity<>(journalById.get(),HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>(HttpStatus.FORBIDDEN);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("id/{id}")
    public ResponseEntity<?> updateJournalById(@PathVariable ObjectId id, @RequestBody JournalEntry updatedEntry)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userEntryService.getUserByUsername(username);
        List<JournalEntry> collect = user.getUserJournalEntries().stream().filter(x -> x.getId().equals(id)).toList();
        if(!collect.isEmpty()) {
            JournalEntry old = journalEntryService.getJournalById(id).orElse(null);
            if (updatedEntry != null) {
                old.setTitle(updatedEntry.getTitle() != null && !updatedEntry.getTitle().equals("") ? updatedEntry.getTitle() : old.getTitle());
                old.setContent(updatedEntry.getContent() != null && !updatedEntry.getContent().equals("") ? updatedEntry.getContent() : old.getContent());
                journalEntryService.saveEntry(old);
                return new ResponseEntity<>(old, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/id/{deleteId}")
    @Transactional
    public ResponseEntity<?> deleteJournalById(@PathVariable ObjectId deleteId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userEntryService.getUserByUsername(username);
        boolean isRemoved = user.getUserJournalEntries().removeIf(x -> x.getId().equals(deleteId));
        if(isRemoved) {
            userEntryService.saveEntry(user);
            journalEntryService.deleteJournalById(deleteId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



}
