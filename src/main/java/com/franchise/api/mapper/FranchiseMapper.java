package com.franchise.api.mapper;

import com.franchise.api.dto.FranchiseResponse;
import com.franchise.api.entity.Franchise;

public class FranchiseMapper {

    private FranchiseMapper() {}

    public static FranchiseResponse toResponse(Franchise franchise) {
        return new FranchiseResponse(
                franchise.getId(),
                franchise.getName()
        );
    }
}
