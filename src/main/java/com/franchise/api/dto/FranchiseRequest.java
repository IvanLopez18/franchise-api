package com.franchise.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FranchiseRequest(

        @NotBlank(message = "El nombre de la franquicia es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String name

) {}
