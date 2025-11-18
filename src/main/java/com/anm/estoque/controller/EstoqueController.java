package com.anm.estoque.controller;

import org.springframework.web.bind.annotation.RestController;

import com.anm.estoque.model.ProdutoModelo;
import com.anm.estoque.repository.ProdutoRepositorio;
import com.anm.estoque.service.ProdutoServico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
public class EstoqueController {
    @Autowired
    private ProdutoServico ps;

    @GetMapping("/")
    public void testeApi() {
        System.out.println("A API está funcionando!");
    }

    @GetMapping("/listar")
    public Iterable<ProdutoModelo> listar() {
        return ps.listar();
    }
}