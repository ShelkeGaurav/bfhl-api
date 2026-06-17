package com.bfhl.controller;

import com.bfhl.async.AsyncProcessor;
import com.bfhl.dto.request.BfhlRequest;
import com.bfhl.dto.response.AsyncResponse;
import com.bfhl.dto.response.BfhlResponse;
import com.bfhl.exception.InvalidRequestException;
import com.bfhl.service.BfhlService;
import com.bfhl.util.Constants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/bfhl")
@RequiredArgsConstructor
public class BfhlController {

    private final BfhlService bfhlService;
    private final AsyncProcessor asyncProcessor;

    @Value("${app.async-threshold:10000}")
    private int asyncThreshold;

    @PostMapping
    @Operation(
            summary = "Process BFHL payload",
            description = "Categorizes numbers, alphabets, special characters and calculates statistics"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Processed Successfully",
            content = @Content(
                    schema = @Schema(
                            implementation = BfhlResponse.class
                    )
            )
    )
    public ResponseEntity<?> process(

            @Parameter(
                    description = "Client Request Identifier",
                    required = true
            )
            @RequestHeader("X-Request-Id")
            String requestId,

            @Valid
            @RequestBody
            BfhlRequest request
    ) {

        if (requestId == null || requestId.trim().isEmpty()) {
            throw new InvalidRequestException(
                    "X-Request-Id cannot be empty"
            );
        }

        if (request.getData() == null) {
            throw new InvalidRequestException(
                    "Data array cannot be null"
            );
        }

        if (request.getData().size() >
                Constants.MAX_PAYLOAD_SIZE) {

            throw new InvalidRequestException(
                    "Maximum payload size is 100000"
            );
        }

        log.info(
                "Incoming request requestId={} size={}",
                requestId,
                request.getData().size()
        );

        if (request.getData().size() > asyncThreshold) {

            String correlationId =
                    UUID.randomUUID().toString();

            asyncProcessor.processLargePayload(
                    request,
                    requestId
            );

            log.info(
                    "Async request accepted correlationId={}",
                    correlationId
            );

            return ResponseEntity.accepted()
                    .body(
                            AsyncResponse.builder()
                                    .isSuccess(true)
                                    .correlationId(correlationId)
                                    .message(
                                            "Large payload accepted for asynchronous processing"
                                    )
                                    .build()
                    );
        }

        BfhlResponse response =
                bfhlService.processRequest(
                        request,
                        requestId
                );

        return ResponseEntity.ok(response);
    }
}