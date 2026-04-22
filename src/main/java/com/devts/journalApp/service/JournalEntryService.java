package com.devts.journalApp.service;

import com.devts.journalApp.entity.JournalEntry;
import com.devts.journalApp.repository.JournalEntryRepository;
import jdk.jfr.Category;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public JournalEntry saveEntry(JournalEntry journalEntry) {
        journalEntryRepository.save(journalEntry);
        return journalEntry;
    }

    public List<JournalEntry> getAllJournalEntries() {
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getJournalById(ObjectId id) {
        return journalEntryRepository.findById(id);
    }

    public void deleteJournalById(ObjectId id) {
        journalEntryRepository.deleteById(id);
    }
}
