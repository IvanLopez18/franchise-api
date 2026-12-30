
package com.franchise.api.controller;

import com.franchise.api.dto.BranchRequest;
import com.franchise.api.dto.BranchResponse;
import com.franchise.api.entity.Branch;
import com.franchise.api.mapper.BranchMapper;
import com.franchise.api.service.BranchService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/franchises/{franchiseId}/branches")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @PostMapping
    public ResponseEntity<BranchResponse> createBranch(
            @PathVariable Long franchiseId,
            @Valid @RequestBody BranchRequest request
    ) {
        Branch branch = branchService.createBranch(franchiseId, request);

        return ResponseEntity.status(201)
                .body(BranchMapper.toResponse(branch));
    }

    @GetMapping
    public ResponseEntity<List<BranchResponse>> getBranchesByFranchise(
            @PathVariable Long franchiseId
    ) {
        List<BranchResponse> response = branchService
                .getBranchesByFranchise(franchiseId)
                .stream()
                .map(BranchMapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{branchId}")
    public ResponseEntity<BranchResponse> updateBranchName(
            @PathVariable Long franchiseId,
            @PathVariable Long branchId,
            @Valid @RequestBody BranchRequest request
    ) {
        Branch branch = branchService.getBranchById(branchId);

        if (!branch.getFranchise().getId().equals(franchiseId)) {
            throw new IllegalArgumentException(
                    "La sucursal no pertenece a la franquicia indicada"
            );
        }

        Branch updatedBranch = branchService.updateBranchName(branchId, request);

        return ResponseEntity.ok(BranchMapper.toResponse(updatedBranch));
    }
}