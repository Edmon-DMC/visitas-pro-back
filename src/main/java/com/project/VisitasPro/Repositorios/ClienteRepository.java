package com.project.VisitasPro.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.VisitasPro.Entidades.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}