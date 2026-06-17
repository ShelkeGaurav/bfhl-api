package com.bfhl.service;

import com.bfhl.dto.request.BfhlRequest;
import com.bfhl.dto.response.BfhlResponse;
import com.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setup() {
        service = new BfhlServiceImpl();
    }

    @Test
    void shouldProcessBasicInput() {

        BfhlRequest request =
                BfhlRequest.builder()
                        .data(
                                List.of(
                                        "A",
                                        "1",
                                        "22",
                                        "$",
                                        "B",
                                        "7"
                                )
                        )
                        .build();

        BfhlResponse response =
                service.processRequest(
                        request,
                        "REQ-1001"
                );

        assertTrue(response.isSuccess());

        assertEquals(
                "REQ-1001",
                response.getRequestId()
        );

        assertEquals(
                2,
                response.getAlphabetCount()
        );

        assertEquals(
                3,
                response.getNumberCount()
        );

        assertEquals(
                "30",
                response.getSum()
        );
    }

    @Test
    void shouldDetectDuplicates() {

        BfhlRequest request =
                BfhlRequest.builder()
                        .data(
                                List.of(
                                        "10",
                                        "10",
                                        "A",
                                        "A"
                                )
                        )
                        .build();

        BfhlResponse response =
                service.processRequest(
                        request,
                        "REQ-1002"
                );

        assertTrue(
                response.isContainsDuplicates()
        );

        assertEquals(
                2,
                response.getUniqueElementCount()
        );
    }

    @Test
    void shouldIgnoreNullAndBlankValues() {

        BfhlRequest request =
                BfhlRequest.builder()
                        .data(
                                List.of(
                                        "",
                                        " ",
                                        "A"
                                )
                        )
                        .build();

        BfhlResponse response =
                service.processRequest(
                        request,
                        "REQ-1003"
                );

        assertEquals(
                1,
                response.getAlphabetCount()
        );
    }
}