package com.baozistore.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozistore.br.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}