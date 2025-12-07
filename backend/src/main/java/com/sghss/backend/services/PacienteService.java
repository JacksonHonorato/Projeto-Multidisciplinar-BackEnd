package com.sghss.backend.services;

import com.sghss.backend.models.Paciente;
import com.sghss.backend.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository repo;

    public Paciente save(Paciente p) {
        return repo.save(p);
    }

    public List<Paciente> findAll() {
        return repo.findAll();
    }

    public Paciente update(Long id, Paciente dados) {
        Paciente p = repo.findById(id).orElse(null);
        if (p == null) return null;

        p.setNome(dados.getNome());
        p.setCpf(dados.getCpf());
        p.setEmail(dados.getEmail());
        p.setTelefone(dados.getTelefone());
        p.setDataNascimento(dados.getDataNascimento());

        return repo.save(p);
    }

    public boolean delete(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
