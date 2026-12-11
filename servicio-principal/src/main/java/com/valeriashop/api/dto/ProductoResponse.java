package com.valeriashop.api.dto;

import java.math.BigDecimal;

public class ProductoResponse {

    public Long id;
    public String nombre;
    public String descripcion;
    public BigDecimal precio;
    public Long categoriaId;
    public String categoria;
    public BigDecimal descuento;
    public BigDecimal precioFinal;
}