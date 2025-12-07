package com.sghss.backend.controllers;

import com.sghss.backend.models.Paciente;
import com.sghss.backend.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping
    public Paciente save(@RequestBody Paciente p) {
        return service.save(p);
    }

    @GetMapping
    public List<Paciente> list() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public Paciente update(@PathVariable Long id, @RequestBody Paciente p) {
        return service.update(id, p);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id) ? "Removido" : "Não encontrado";
    }
}

