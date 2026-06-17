package com.bfhl.service;

import com.bfhl.dto.request.BfhlRequest;
import com.bfhl.dto.response.BfhlResponse;

public interface BfhlService {

    BfhlResponse processRequest(
            BfhlRequest request,
            String requestId
    );

}