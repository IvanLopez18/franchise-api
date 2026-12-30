package com.franchise.api.service;

import com.franchise.api.dto.ProductRequest;
import com.franchise.api.dto.StockUpdateRequest;
import com.franchise.api.entity.Branch;
import com.franchise.api.entity.Product;
import com.franchise.api.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.franchise.api.dto.TopStockProductResponse;
import com.franchise.api.exception.ResourceNotFoundException;
import com.franchise.api.dto.ProductUpdateRequest;

import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final BranchService branchService;

    public ProductService(
            ProductRepository productRepository,
            BranchService branchService
    ) {
        this.productRepository = productRepository;
        this.branchService = branchService;
    }

    public Product createProduct(Long branchId, ProductRequest request) {

        validateStock(request.stock());

        Branch branch = branchService.getBranchById(branchId);

        Product product = new Product();
        product.setName(request.name().trim());
        product.setStock(request.stock());
        product.setBranch(branch);

        return productRepository.save(product);
    }

    @Transactional(readOnly = true)
    public List<Product> getProductsByBranch(Long branchId) {

        branchService.getBranchById(branchId);

        return productRepository.findByBranchId(branchId);
    }

    @Transactional(readOnly = true)
    public Product getProductById(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró el producto con ID: " + id
                ));
    }

    public Product updateStock(Long id, StockUpdateRequest request) {

        validateStock(request.stock());

        Product product = getProductById(id);
        product.setStock(request.stock());

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, ProductUpdateRequest request) {

        if (request.name() == null && request.stock() == null) {
            throw new IllegalArgumentException(
                    "Debes proporcionar al menos un campo para actualizar"
            );
        }

        Product product = getProductById(id);

        if (request.name() != null) {
            if (request.name().isBlank()) {
                throw new IllegalArgumentException(
                        "El nombre del producto no puede estar vacío"
                );
            }

            product.setName(request.name().trim());
        }

        if (request.stock() != null) {
            validateStock(request.stock());
            product.setStock(request.stock());
        }

        return productRepository.save(product);
    }

    public void deleteProduct(Long branchId, Long productId) {

        Product product = productRepository
                .findByIdAndBranchId(productId, branchId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró el producto en la sucursal indicada"
                ));

        productRepository.delete(product);
    }

    private void validateStock(Integer stock) {

        if (stock == null || stock < 0) {
            throw new IllegalArgumentException(
                    "El stock no puede ser nulo ni negativo"
            );
        }
    }


    @Transactional(readOnly = true)
    public List<TopStockProductResponse> getTopStockProductsByFranchise(
            Long franchiseId
    ) {
        return branchService.getBranchesByFranchise(franchiseId)
                .stream()
                .map(branch -> {
                    List<Product> products =
                            productRepository.findByBranchId(branch.getId());

                    if (products.isEmpty()) {
                        return null;
                    }

                    int maxStock = products.stream()
                            .mapToInt(Product::getStock)
                            .max()
                            .orElse(0);

                    return products.stream()
                            .filter(product -> product.getStock() == maxStock)
                            .map(product -> new TopStockProductResponse(
                                    branch.getId(),
                                    branch.getName(),
                                    product.getId(),
                                    product.getName(),
                                    product.getStock()
                            ))
                            .toList();
                })
                .filter(java.util.Objects::nonNull)
                .flatMap(List::stream)
                .toList();
    }

}
