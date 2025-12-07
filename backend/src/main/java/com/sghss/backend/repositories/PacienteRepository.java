package com.sghss.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sghss.backend.models.Paciente;
import java.util.Optional;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByCpf(String cpf);
}
