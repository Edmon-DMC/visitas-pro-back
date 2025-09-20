package com.project.VisitasPro.Controladores;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.VisitasPro.Entidades.Empleado;
import com.project.VisitasPro.Repositorios.EmpleadoRepository;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    private final EmpleadoRepository repo;

    public EmpleadoController(EmpleadoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Empleado> getAll() {
        System.out.println("Hello");
        return repo.findAll();
    }

    @PostMapping
    public Empleado create(@RequestBody Empleado empleado) {
        return repo.save(empleado);
    }

    @GetMapping("/{id}")
    public Empleado getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Empleado update(@PathVariable Long id, @RequestBody Empleado updated) {
        Empleado e = repo.findById(id).orElseThrow();
        e.setNombre(updated.getNombre());
        e.setCorreo(updated.getCorreo());
        e.setTelefono(updated.getTelefono());
        e.setCargo(updated.getCargo());
        return repo.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}