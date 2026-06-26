package com.devts.journalApp.service;

import com.devts.journalApp.entity.User;
import com.devts.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.provider.Arguments;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.*;

@ExtendWith({MockitoExtension.class})   //this can be used in place of writing
                                        // initMocks/openMOcks inside @Before method
public class UserDetailsServiceImplTests {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsServiceImpl;

    @Mock
    private UserRepository userRepository;


    @Test
    public void loadUserByUsernameTests() {
        when(userRepository.findUserByUsername(ArgumentMatchers.anyString())).thenReturn(User.builder().username("Ram").password("234qwrfwqf!").roles(List.of("USER")).build());
        UserDetails user = userDetailsServiceImpl.loadUserByUsername("Ram");
        Assertions.assertNotNull(user);
    }

    @Test
    public void duplicateRemoveHashmap()
    {
        HashMap<Integer,String> map = new HashMap<>();
        HashMap<Integer,String> newMap = new HashMap<>();

        map.put(2,"two");
        map.put(2,"two");
        map.put(1,"one");

        HashSet<String> set = new HashSet<>();


        for(Map.Entry<Integer,String> entry: map.entrySet()) {

            if(set.add(entry.getValue())) {
                newMap.put(entry.getKey(), entry.getValue());
            }
        }

        for(Map.Entry<Integer,String> newEntry: newMap.entrySet())
        {
            System.out.println(newEntry.getKey()+" , "+newEntry.getValue());
        }
    }
}
