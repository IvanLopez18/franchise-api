package com.franchise.api.dto;

public record BranchResponse(
        Long id,
        String name,
        Long franchiseId
) {}
