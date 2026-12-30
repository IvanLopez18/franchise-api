package com.franchise.api.mapper;

import com.franchise.api.dto.BranchResponse;
import com.franchise.api.entity.Branch;

public class BranchMapper {

    private BranchMapper() {}

    public static BranchResponse toResponse(Branch branch) {
        return new BranchResponse(
                branch.getId(),
                branch.getName(),
                branch.getFranchise().getId()
        );
    }
}
