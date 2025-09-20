package com.project.VisitasPro.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.VisitasPro.Entidades.ServicioRealizado;

public interface ServicioRealizadoRepository extends JpaRepository<ServicioRealizado, Long> {
}