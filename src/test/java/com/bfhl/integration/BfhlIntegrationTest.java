package com.bfhl.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BfhlIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldProcessRequest()
            throws Exception {

        mockMvc.perform(
                        post("/bfhl")
                                .header(
                                        "X-Request-Id",
                                        "REQ-1001"
                                )
                                .contentType(
                                        "application/json"
                                )
                                .content("""
                                {
                                  "data":[
                                    "A",
                                    "1",
                                    "22",
                                    "$"
                                  ]
                                }
                                """)
                )
                .andExpect(
                        status().isOk()
                )
                .andExpect(
                        jsonPath(
                                "$.isSuccess"
                        ).value(true)
                );
    }
}