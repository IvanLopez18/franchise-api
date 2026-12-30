package com.franchise.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record ProductUpdateRequest(

        @Size(
                max = 100,
                message = "El nombre no puede superar los 100 caracteres"
        )
        String name,

        @Min(
                value = 0,
                message = "El stock no puede ser negativo"
        )
        Integer stock

) {}
