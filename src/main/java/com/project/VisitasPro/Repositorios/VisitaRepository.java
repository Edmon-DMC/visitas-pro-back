package com.project.VisitasPro.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.VisitasPro.Entidades.Visita;

public interface VisitaRepository extends JpaRepository<Visita, Long> {
}