package com.project.VisitasPro.Controladores;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.VisitasPro.Entidades.ServicioRealizado;
import com.project.VisitasPro.Entidades.Visita;
import com.project.VisitasPro.Repositorios.ServicioRealizadoRepository;
import com.project.VisitasPro.Repositorios.VisitaRepository;

@RestController
@RequestMapping("/api/servicios")
public class ServicioRealizadoController {
    private final ServicioRealizadoRepository repo;
    private final VisitaRepository visitaRepo;

    public ServicioRealizadoController(ServicioRealizadoRepository repo, VisitaRepository visitaRepo) {
        this.repo = repo;
        this.visitaRepo = visitaRepo;
    }

    @GetMapping
    public List<ServicioRealizado> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public ServicioRealizado create(@RequestParam Long visitaId,
            @RequestParam String descripcion,
            @RequestParam Double precio) {
        Visita visita = visitaRepo.findById(visitaId).orElseThrow();

        ServicioRealizado s = new ServicioRealizado();
        s.setVisita(visita);
        s.setDescripcion(descripcion);
        s.setPrecio(precio);

        return repo.save(s);
    }

    @GetMapping("/{id}")
    public ServicioRealizado getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public ServicioRealizado update(@PathVariable Long id, @RequestBody ServicioRealizado updated) {
        ServicioRealizado s = repo.findById(id).orElseThrow();
        s.setDescripcion(updated.getDescripcion());
        s.setPrecio(updated.getPrecio());
        return repo.save(s);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}