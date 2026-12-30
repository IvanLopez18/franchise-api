package com.franchise.api.repository;

import com.franchise.api.entity.Franchise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FranchiseRepository extends JpaRepository<Franchise, Long> {

    boolean existsByNameIgnoreCase(String name);
}
