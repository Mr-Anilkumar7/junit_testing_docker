package com.junit.junit_testing.controller;

import com.junit.junit_testing.service.MsgService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.mockito.Mockito.when;

@WebMvcTest(controllers = MsgRestController.class)
public class MsgRestControllerTest {

    @MockitoBean //creating a dummy object
    private MsgService msgService;

    @Autowired
    private MockMvc mockMvc; // to send req for rest controller method

    // if me make @Test dsable that entire code is not a test case so no problme/ not issue even if we not comment of entire mrthd
    // @Test
    public void testWelcomeMsg() throws Exception {

        // defining mock object method behaviour for isolated unit testing
        when(msgService.getWelcomeMsg()).thenReturn("Dummy Text");

        MockHttpServletRequestBuilder req = MockMvcRequestBuilders.get("/welcome");

        MvcResult result = mockMvc.perform(req).andReturn();

        MockHttpServletResponse response = result.getResponse();

        int actualStatus = response.getStatus();

        Assertions.assertEquals(200, actualStatus);
    }

    //@Test
    public void testWelcomeMsg2() throws Exception {

        // defining mock object method behaviour for isolated unit testing
        when(msgService.getWelcomeMsg()).thenReturn(null); //due to null test case failed- it means original code not properly.

        MockHttpServletRequestBuilder req = MockMvcRequestBuilders.get("/welcome");

        MvcResult result = mockMvc.perform(req).andReturn();

        MockHttpServletResponse response = result.getResponse();

        int actualStatus = response.getStatus();

        Assertions.assertEquals(200, actualStatus);

    }

    @Test
    public void testWelcomeMsg3() throws Exception {

        // defining mock object method behaviour for isolated unit testing
        when(msgService.getWelcomeMsg()).thenThrow(RuntimeException.class); //due to null test case failed- it means original code not properly.

        MockHttpServletRequestBuilder req = MockMvcRequestBuilders.get("/welcome");

        MvcResult result = mockMvc.perform(req).andReturn();

        MockHttpServletResponse response = result.getResponse();

        int actualStatus = response.getStatus();

        Assertions.assertEquals(500, actualStatus);
    }
}
