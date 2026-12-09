package com.example.articulos.service;

import java.util.List;
import java.util.Optional;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.articulos.model.Articulo;
import com.example.articulos.repository.ArticuloRepository;

@Service
public class ArticuloServiceImpl implements ArticuloService{

    private final ArticuloRepository articuloRepository;

    //@Autowired
    //Como tengo un solo constructor no necesito @Autowired, si tuviera mas tendria que ponerlo
    public ArticuloServiceImpl(ArticuloRepository articuloRepository){
        this.articuloRepository = articuloRepository;
    }

    public List<Articulo> listarArticulos(){
        return articuloRepository.findAll();
    }

    public Optional<Articulo> obtenerArticuloPorId(Long id){
        return articuloRepository.findById(id);
    }

    public Articulo guardarArticulo(Articulo articulo){
        return articuloRepository.save(articulo);
    }

    public Articulo actualizarArticulo(Long id, Articulo articulo){
        articulo.setId(id);
        return articuloRepository.save(articulo);
    }

    public void eliminarArticulo(Long id){
        articuloRepository.deleteById(id);
    }

}
