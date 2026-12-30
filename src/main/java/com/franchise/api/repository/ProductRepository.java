package com.franchise.api.repository;

import com.franchise.api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByBranchId(Long branchId);

    Optional<Product> findByIdAndBranchId(Long id, Long branchId);
}
