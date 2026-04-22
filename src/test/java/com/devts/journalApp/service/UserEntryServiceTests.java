package com.devts.journalApp.service;

import com.devts.journalApp.entity.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserEntryServiceTests {

    @Autowired
    UserEntryService userEntryService;

    @ParameterizedTest
    @ValueSource(strings = {
        "Ram",
        "Shyam",
        "Vipul"
    })

    public void getUserByUsernameTest(String name) {
        assertNotNull(userEntryService.getUserByUsername(name));
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,2,3",
            "3,3,9"
    })
    public void testingParameterizedTests(int a, int b, int expected) {
        assertEquals(expected, a + b);
    }

    @ParameterizedTest
    @ArgumentsSource(UserArgumentsProvider.class)
    public void saveNewUserTest(User testUser) {
        assertTrue(userEntryService.saveNewEntry(testUser));
    }
}
