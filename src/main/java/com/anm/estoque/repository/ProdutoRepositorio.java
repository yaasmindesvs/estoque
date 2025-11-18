package com.anm.estoque.repository;

import org.springframework.data.repository.CrudRepository;

import com.anm.estoque.model.ProdutoModelo;

public interface ProdutoRepositorio extends CrudRepository<ProdutoModelo, Long> {
    
}
