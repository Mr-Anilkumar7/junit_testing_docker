package com.junit.junit_testing.controller;

import com.junit.junit_testing.service.MsgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {

    @Autowired
    private MsgService msgService;

    @GetMapping("/welcome")
    public String welcomeMsg(){
        String welcomeMsg=msgService.getWelcomeMsg();

        String formattedMsg=null;

        if(welcomeMsg != null){
            String formatting=welcomeMsg.toUpperCase();
        }
        return welcomeMsg;
    }

}
