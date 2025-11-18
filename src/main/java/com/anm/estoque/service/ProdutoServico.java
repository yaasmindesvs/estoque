package com.anm.estoque.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anm.estoque.model.ProdutoModelo;
import com.anm.estoque.repository.ProdutoRepositorio;

@Service
public class ProdutoServico {
    @Autowired
    private ProdutoRepositorio pdr;

    public Iterable<ProdutoModelo> listar(){
        return pdr.findAll();
    }
}
