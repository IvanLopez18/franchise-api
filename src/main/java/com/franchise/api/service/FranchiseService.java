package com.franchise.api.service;

import com.franchise.api.dto.FranchiseRequest;
import com.franchise.api.entity.Franchise;
import com.franchise.api.repository.FranchiseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.franchise.api.exception.ResourceNotFoundException;
import com.franchise.api.exception.DuplicateResourceException;

import java.util.List;

@Service
@Transactional
public class FranchiseService {

    private final FranchiseRepository franchiseRepository;

    public FranchiseService(FranchiseRepository franchiseRepository) {
        this.franchiseRepository = franchiseRepository;
    }

    public Franchise createFranchise(FranchiseRequest request) {

        if (franchiseRepository.existsByNameIgnoreCase(request.name().trim())) {
            throw new DuplicateResourceException(
                    "Ya existe una franquicia con ese nombre"
            );
        }

        Franchise franchise = new Franchise();
        franchise.setName(request.name().trim());

        return franchiseRepository.save(franchise);
    }

    @Transactional(readOnly = true)
    public Franchise getFranchiseById(Long id) {
        return franchiseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró la franquicia con ID: " + id
                ));
    }

    @Transactional(readOnly = true)
    public List<Franchise> getAllFranchises() {
        return franchiseRepository.findAll();
    }

    public Franchise updateFranchiseName(Long id, FranchiseRequest request) {

        Franchise franchise = getFranchiseById(id);
        String newName = request.name().trim();

        if (!franchise.getName().equalsIgnoreCase(newName)
                && franchiseRepository.existsByNameIgnoreCase(newName)) {
            throw new DuplicateResourceException(
                    "Ya existe una franquicia con ese nombre"
            );
        }

        franchise.setName(newName);

        return franchiseRepository.save(franchise);
    }
}
