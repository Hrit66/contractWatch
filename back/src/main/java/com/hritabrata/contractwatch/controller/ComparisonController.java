package com.hritabrata.contractwatch.controller;

import com.hritabrata.contractwatch.dto.CompareRequest;
import com.hritabrata.contractwatch.model.Change;
import com.hritabrata.contractwatch.service.ComparisonService;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ComparisonController {

    private final ComparisonService comparisonService;

    @PostMapping("/compare")
    public List<Change> compare(
            @Valid @RequestBody CompareRequest request) {

        return comparisonService.compare(request);
    }
}