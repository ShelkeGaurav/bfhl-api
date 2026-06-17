package com.bfhl.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BfhlRequest {

    @NotNull(message = "data array cannot be null")
    @Size(
            min = 1,
            max = 100000,
            message = "data array size must be between 1 and 100000"
    )
    private List<String> data;
}