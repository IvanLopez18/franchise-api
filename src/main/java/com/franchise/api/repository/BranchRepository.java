package com.franchise.api.repository;

import com.franchise.api.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {

    List<Branch> findByFranchiseId(Long franchiseId);

    Optional<Branch> findByIdAndFranchiseId(Long id, Long franchiseId);
}
