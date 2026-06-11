package com.baozistore.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozistore.br.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}