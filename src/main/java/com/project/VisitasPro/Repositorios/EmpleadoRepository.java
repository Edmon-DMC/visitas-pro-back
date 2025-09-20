package com.project.VisitasPro.Repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.VisitasPro.Entidades.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}