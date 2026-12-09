package com.example.articulos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.articulos.model.Articulo;

public interface ArticuloRepository extends JpaRepository<Articulo, Long> {

}
