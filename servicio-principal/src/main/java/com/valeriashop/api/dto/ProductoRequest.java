package com.valeriashop.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductoRequest {

    @NotBlank
    public String nombre;

    @NotBlank
    public String descripcion;

    @NotNull
    @DecimalMin("0.01")
    public BigDecimal precio;

    @NotNull
    @Positive
    public Long categoriaId;
}