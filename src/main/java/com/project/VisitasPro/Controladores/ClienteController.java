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

import com.project.VisitasPro.Entidades.Cliente;
import com.project.VisitasPro.Repositorios.ClienteRepository;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteRepository repo;

    public ClienteController(ClienteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Cliente> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Cliente create(@RequestBody Cliente cliente) {
        return repo.save(cliente);
    }

    @GetMapping("/{id}")
    public Cliente getById(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Cliente update(@PathVariable Long id, @RequestBody Cliente updated) {
        Cliente c = repo.findById(id).orElseThrow();
        c.setNombre(updated.getNombre());
        c.setApellido(updated.getApellido());
        c.setCedula(updated.getCedula());
        c.setTelefono(updated.getTelefono());
        c.setDireccion(updated.getDireccion());
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}