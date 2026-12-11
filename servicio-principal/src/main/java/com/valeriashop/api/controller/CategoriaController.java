package com.valeriashop.api.controller;

import com.valeriashop.api.dto.CategoriaResponse;
import com.valeriashop.api.dto.ProductoResponse;
import com.valeriashop.api.service.ProductoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final ProductoService productoService;

    public CategoriaController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<CategoriaResponse> listar() {
        return productoService.categorias();
    }

    @GetMapping("/{id}/productos")
    public List<ProductoResponse> productos(
            @PathVariable Long id) {

        return productoService.porCategoria(id);
    }
}