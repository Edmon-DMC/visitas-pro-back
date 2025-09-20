package com.project.VisitasPro.Controladores;

import java.time.LocalDate;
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

import com.project.VisitasPro.Entidades.Cliente;
import com.project.VisitasPro.Entidades.Empleado;
import com.project.VisitasPro.Entidades.Visita;
import com.project.VisitasPro.Repositorios.ClienteRepository;
import com.project.VisitasPro.Repositorios.EmpleadoRepository;
import com.project.VisitasPro.Repositorios.VisitaRepository;

@RestController
@RequestMapping("/api/visitas")
public class VisitaController {
    private final VisitaRepository visitaRepo;
    private final ClienteRepository clienteRepo;
    private final EmpleadoRepository empleadoRepo;

    public VisitaController(VisitaRepository visitaRepo, ClienteRepository clienteRepo, EmpleadoRepository empleadoRepo) {
        this.visitaRepo = visitaRepo;
        this.clienteRepo = clienteRepo;
        this.empleadoRepo = empleadoRepo;
    }

    @GetMapping
    public List<Visita> getAll() {
        return visitaRepo.findAll();
    }

    @PostMapping
    public Visita create(@RequestParam Long clienteId,
                         @RequestParam Long empleadoId,
                         @RequestParam(required = false) String observaciones) {
        Cliente cliente = clienteRepo.findById(clienteId).orElseThrow();
        Empleado empleado = empleadoRepo.findById(empleadoId).orElseThrow();

        Visita visita = new Visita();
        visita.setFecha(LocalDate.now());
        visita.setCliente(cliente);
        visita.setEmpleado(empleado);
        visita.setObservaciones(observaciones);

        return visitaRepo.save(visita);
    }

    @GetMapping("/{id}")
    public Visita getById(@PathVariable Long id) {
        return visitaRepo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Visita update(@PathVariable Long id, @RequestBody Visita updated) {
        Visita v = visitaRepo.findById(id).orElseThrow();
        v.setFecha(updated.getFecha());
        v.setCliente(updated.getCliente());
        v.setEmpleado(updated.getEmpleado());
        v.setObservaciones(updated.getObservaciones());
        return visitaRepo.save(v);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        visitaRepo.deleteById(id);
    }
}