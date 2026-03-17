package com.controleclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controleclientes.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}