package com.bfhl.controller;

import com.bfhl.service.BfhlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BfhlController.class)
class BfhlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BfhlService bfhlService;

    @Test
    void shouldRejectMissingHeader()
            throws Exception {

        mockMvc.perform(
                        post("/bfhl")
                                .contentType(
                                        "application/json"
                                )
                                .content("""
                                {
                                  "data":["A"]
                                }
                                """)
                )
                .andExpect(
                        status().isBadRequest()
                );
    }
}