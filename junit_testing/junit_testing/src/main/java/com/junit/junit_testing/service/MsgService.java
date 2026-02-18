package com.junit.junit_testing.service;

import org.springframework.stereotype.Service;

@Service
public class MsgService {

    public String getWelcomeMsg(){
        String msg="Welcome to JUnit testing";
        return msg;
    }
    public String getGreetMsg(){
        String msg=" Good Mrng..!!";
        return msg;
    }
}
