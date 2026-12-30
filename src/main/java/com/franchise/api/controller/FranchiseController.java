package com.franchise.api.controller;

import com.franchise.api.dto.FranchiseRequest;
import com.franchise.api.dto.FranchiseResponse;
import com.franchise.api.entity.Franchise;
import com.franchise.api.mapper.FranchiseMapper;
import com.franchise.api.service.FranchiseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/franchises")
public class FranchiseController {

    private final FranchiseService franchiseService;

    public FranchiseController(FranchiseService franchiseService) {
        this.franchiseService = franchiseService;
    }

    @PostMapping
    public ResponseEntity<FranchiseResponse> createFranchise(
            @Valid @RequestBody FranchiseRequest request
    ) {
        Franchise franchise = franchiseService.createFranchise(request);

        FranchiseResponse response = FranchiseMapper.toResponse(franchise);

        return ResponseEntity
                .created(URI.create("/api/franchises/" + franchise.getId()))
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FranchiseResponse> getFranchiseById(
            @PathVariable Long id
    ) {
        Franchise franchise = franchiseService.getFranchiseById(id);

        return ResponseEntity.ok(FranchiseMapper.toResponse(franchise));
    }

    @GetMapping
    public ResponseEntity<List<FranchiseResponse>> getAllFranchises() {

        List<FranchiseResponse> response = franchiseService
                .getAllFranchises()
                .stream()
                .map(FranchiseMapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<FranchiseResponse> updateFranchiseName(
            @PathVariable Long id,
            @Valid @RequestBody FranchiseRequest request
    ) {
        Franchise franchise = franchiseService.updateFranchiseName(id, request);

        return ResponseEntity.ok(FranchiseMapper.toResponse(franchise));
    }
}
