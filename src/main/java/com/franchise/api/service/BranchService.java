package com.franchise.api.service;

import com.franchise.api.dto.BranchRequest;
import com.franchise.api.entity.Branch;
import com.franchise.api.entity.Franchise;
import com.franchise.api.repository.BranchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.franchise.api.exception.ResourceNotFoundException;

import java.util.List;

@Service
@Transactional
public class BranchService {

    private final BranchRepository branchRepository;
    private final FranchiseService franchiseService;

    public BranchService(
            BranchRepository branchRepository,
            FranchiseService franchiseService
    ) {
        this.branchRepository = branchRepository;
        this.franchiseService = franchiseService;
    }

    public Branch createBranch(Long franchiseId, BranchRequest request) {

        Franchise franchise = franchiseService.getFranchiseById(franchiseId);

        Branch branch = new Branch();
        branch.setName(request.name().trim());
        branch.setFranchise(franchise);

        return branchRepository.save(branch);
    }

    @Transactional(readOnly = true)
    public List<Branch> getBranchesByFranchise(Long franchiseId) {

        franchiseService.getFranchiseById(franchiseId);

        return branchRepository.findByFranchiseId(franchiseId);
    }

    @Transactional(readOnly = true)
    public Branch getBranchById(Long id) {

        return branchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró la sucursal con ID: " + id
                ));
    }

    public Branch updateBranchName(Long id, BranchRequest request) {

        Branch branch = getBranchById(id);
        branch.setName(request.name().trim());

        return branchRepository.save(branch);
    }
}
