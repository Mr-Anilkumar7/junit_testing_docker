package com.junit.junit_testing.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MsgServiceTest {

    @Autowired
    private MsgService msgService;

    @Test
    public void testWelcomeMsg(){

        //calling target method
        String welcomeMsg=msgService.getWelcomeMsg();

        //validating the result
        Assertions.assertNotNull(welcomeMsg);
    }

    @Test
    public void testgetGreetMsg(){
        //calling target method
        String greetMsg=msgService.getGreetMsg();

        //validating the result
        Assertions.assertNotNull(greetMsg);
    }
}

