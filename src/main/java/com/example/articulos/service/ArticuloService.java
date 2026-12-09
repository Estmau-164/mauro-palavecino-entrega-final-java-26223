package com.example.articulos.service;

import java.util.List;
import java.util.Optional;

import com.example.articulos.model.Articulo;

public interface ArticuloService {

    List<Articulo> listarArticulos();

    Optional<Articulo> obtenerArticuloPorId(Long id);

    Articulo guardarArticulo(Articulo articulo);

    Articulo actualizarArticulo(Long id, Articulo articulo);

    void eliminarArticulo(Long id);
}
