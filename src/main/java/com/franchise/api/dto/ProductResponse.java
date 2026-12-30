package com.franchise.api.dto;

public record ProductResponse(
        Long id,
        String name,
        Integer stock,
        Long branchId
) {}
