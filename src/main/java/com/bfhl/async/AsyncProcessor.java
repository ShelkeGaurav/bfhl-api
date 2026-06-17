package com.bfhl.async;

import com.bfhl.dto.request.BfhlRequest;
import com.bfhl.dto.response.BfhlResponse;
import com.bfhl.service.BfhlService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class AsyncProcessor {

    private final BfhlService bfhlService;

    @Async("bfhlExecutor")
    public CompletableFuture<BfhlResponse> processLargePayload(
            BfhlRequest request,
            String requestId
    ) {

        log.info(
                "Async processing started requestId={} records={}",
                requestId,
                request.getData().size()
        );

        BfhlResponse response =
                bfhlService.processRequest(request, requestId);

        log.info(
                "Async processing completed requestId={}",
                requestId
        );

        return CompletableFuture.completedFuture(response);
    }
}