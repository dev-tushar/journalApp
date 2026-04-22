//package com.devts.journalApp.controller;
//
//import com.devts.journalApp.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//
//    private Map<Long, JournalEntry> journalEntries = new HashMap<Long, JournalEntry>();
//
//    @GetMapping
//    public List<JournalEntry> getAllJournals() {
//        return  new ArrayList<>(journalEntries.values());
//    }
//
//    @PostMapping
//    public boolean postJournal(@RequestBody JournalEntry entry) {
//        journalEntries.put(entry.getId(),entry);
//        return true;
//    }
//
//    @GetMapping("id/{myId}")
//    public JournalEntry getJournalById(@PathVariable Long myId) {
//        return journalEntries.get(myId);
//    }
//
//    @PutMapping("id/{id}")
//    public boolean updateJournalById(@PathVariable long id, @RequestBody JournalEntry updatedEntry)
//    {
//        journalEntries.put(id, updatedEntry);
//        return true;
//    }
//
//    @DeleteMapping("id/{deleteId}")
//    public boolean deleteJournalById(@PathVariable long deleteId) {
//        journalEntries.remove(deleteId);
//        return true;
//    }
//
//
//
//}
