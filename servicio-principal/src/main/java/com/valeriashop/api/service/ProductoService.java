package com.valeriashop.api.service;

import com.valeriashop.api.dto.*;
import com.valeriashop.api.entity.*;
import com.valeriashop.api.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final DescuentoService descuentoService;

    public ProductoService(
            ProductoRepository productoRepository,
            CategoriaRepository categoriaRepository,
            DescuentoService descuentoService) {

        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.descuentoService = descuentoService;
    }

    public List<ProductoResponse> listar() {

        List<ProductoResponse> respuesta = new ArrayList<>();

        for (Producto producto : productoRepository.findAll()) {
            respuesta.add(convertir(producto));
        }

        return respuesta;
    }

    public ProductoResponse buscar(Long id) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado"));

        return convertir(producto);
    }

    public List<ProductoResponse> porCategoria(Long id) {

        if (!categoriaRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Categoria no encontrada");
        }

        List<ProductoResponse> respuesta = new ArrayList<>();

        for (Producto producto :
                productoRepository.findByCategoriaId(id)) {

            respuesta.add(convertir(producto));
        }

        return respuesta;
    }

    public ProductoResponse agregar(ProductoRequest request) {

        Categoria categoria = categoriaRepository
                .findById(request.categoriaId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La categoria no existe"));

        Producto producto = new Producto(
                request.nombre,
                request.descripcion,
                request.precio,
                categoria
        );

        Producto guardado = productoRepository.save(producto);

        return convertir(guardado);
    }

    public List<CategoriaResponse> categorias() {

        List<CategoriaResponse> respuesta = new ArrayList<>();

        for (Categoria categoria : categoriaRepository.findAll()) {

            CategoriaResponse dto = new CategoriaResponse();

            dto.id = categoria.getId();
            dto.nombre = categoria.getNombre();
            dto.productos = porCategoria(categoria.getId());

            respuesta.add(dto);
        }

        return respuesta;
    }

    private ProductoResponse convertir(Producto producto) {

        ProductoResponse dto = new ProductoResponse();

        dto.id = producto.getId();
        dto.nombre = producto.getNombre();
        dto.descripcion = producto.getDescripcion();
        dto.precio = producto.getPrecio();
        dto.categoriaId = producto.getCategoria().getId();
        dto.categoria = producto.getCategoria().getNombre();

        DescuentoResponse descuento = descuentoService.calcular(
                producto.getPrecio(),
                producto.getCategoria().getNombre()
        );

        if (descuento != null) {
            dto.descuento = descuento.porcentaje;
            dto.precioFinal = descuento.precioFinal;
        }

        return dto;
    }
}