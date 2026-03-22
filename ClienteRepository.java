package com.exemplo.clientes_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.clientes_api.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Cliente findByEmail(String email);

    List<Cliente> findByNome(String nome);

    List<Cliente> findByNomeStartingWith(String nome);
}