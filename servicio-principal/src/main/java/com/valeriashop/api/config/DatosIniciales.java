package com.valeriashop.api.config;

import com.valeriashop.api.entity.Categoria;
import com.valeriashop.api.entity.Producto;
import com.valeriashop.api.repository.CategoriaRepository;
import com.valeriashop.api.repository.ProductoRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DatosIniciales {

    @Bean
    public CommandLineRunner cargarDatos(
            CategoriaRepository categoriaRepository,
            ProductoRepository productoRepository) {

        return args -> {

            if (categoriaRepository.count() == 0) {

                Categoria ropa = categoriaRepository.save(
                        new Categoria("Ropa"));

                Categoria belleza = categoriaRepository.save(
                        new Categoria("Belleza"));

                Categoria accesorios = categoriaRepository.save(
                        new Categoria("Accesorios"));

                Categoria calzado = categoriaRepository.save(
                        new Categoria("Calzado"));

                productoRepository.save(new Producto(
                        "Blusa", "Blusa blanca de algodón",
                        new BigDecimal("350.00"), ropa));

                productoRepository.save(new Producto(
                        "Vestido", "Vestido casual",
                        new BigDecimal("600.00"), ropa));

                productoRepository.save(new Producto(
                        "Labial", "Labial color rosa",
                        new BigDecimal("180.00"), belleza));

                productoRepository.save(new Producto(
                        "Mascara de pestanas", "Color negro",
                        new BigDecimal("250.00"), belleza));

                productoRepository.save(new Producto(
                        "Bolsa", "Bolsa de mano",
                        new BigDecimal("450.00"), accesorios));

                productoRepository.save(new Producto(
                        "Collar", "Collar dorado",
                        new BigDecimal("220.00"), accesorios));

                productoRepository.save(new Producto(
                        "Tenis", "Tenis blancos",
                        new BigDecimal("850.00"), calzado));

                productoRepository.save(new Producto(
                        "Sandalias", "Sandalias casuales",
                        new BigDecimal("400.00"), calzado));

                System.out.println(
                        "Datos iniciales de ValeriaShop registrados");
            }
        };
    }
}