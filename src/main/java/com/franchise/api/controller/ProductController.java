
package com.franchise.api.controller;

import com.franchise.api.dto.ProductRequest;
import com.franchise.api.dto.ProductResponse;
import com.franchise.api.dto.StockUpdateRequest;
import com.franchise.api.dto.TopStockProductResponse;
import com.franchise.api.entity.Product;
import com.franchise.api.mapper.ProductMapper;
import com.franchise.api.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.franchise.api.dto.ProductUpdateRequest;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/api/branches/{branchId}/products")
    public ResponseEntity<ProductResponse> createProduct(
            @PathVariable Long branchId,
            @Valid @RequestBody ProductRequest request
    ) {
        Product product = productService.createProduct(branchId, request);

        return ResponseEntity.status(201)
                .body(ProductMapper.toResponse(product));
    }

    @GetMapping("/api/branches/{branchId}/products")
    public ResponseEntity<List<ProductResponse>> getProductsByBranch(
            @PathVariable Long branchId
    ) {
        List<ProductResponse> response = productService
                .getProductsByBranch(branchId)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/api/products/{productId}/stock")
    public ResponseEntity<ProductResponse> updateStock(
            @PathVariable Long productId,
            @Valid @RequestBody StockUpdateRequest request
    ) {
        Product product = productService.updateStock(productId, request);

        return ResponseEntity.ok(ProductMapper.toResponse(product));
    }


    @PatchMapping("/api/products/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long productId,
            @Valid @RequestBody ProductUpdateRequest request
    ) {
        Product product = productService.updateProduct(productId, request);

        return ResponseEntity.ok(ProductMapper.toResponse(product));
    }


    @DeleteMapping("/api/branches/{branchId}/products/{productId}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long branchId,
            @PathVariable Long productId
    ) {
        productService.deleteProduct(branchId, productId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/api/franchises/{franchiseId}/top-stock-products")
    public ResponseEntity<List<TopStockProductResponse>> getTopStockProducts(
            @PathVariable Long franchiseId
    ) {
        return ResponseEntity.ok(
                productService.getTopStockProductsByFranchise(franchiseId)
        );
    }
}
