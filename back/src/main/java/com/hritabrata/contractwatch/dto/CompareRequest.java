package com.hritabrata.contractwatch.dto;

import java.util.Map;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
@Data
public class CompareRequest {
    @NotNull(message = "Old contract required")
    private Map<String, String> oldContract;
    @NotNull(message = "New contract required")
    private Map<String, String> newContract;

}