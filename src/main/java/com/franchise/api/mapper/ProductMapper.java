package com.franchise.api.mapper;

import com.franchise.api.dto.ProductResponse;
import com.franchise.api.entity.Product;

public class ProductMapper {

    private ProductMapper() {}

    public static ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getStock(),
                product.getBranch().getId()
        );
    }
}