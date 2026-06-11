package com.baozistore.br.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozistore.br.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}