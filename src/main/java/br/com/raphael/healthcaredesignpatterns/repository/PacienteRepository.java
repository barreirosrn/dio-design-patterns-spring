package br.com.raphael.healthcaredesignpatterns.repository;

import br.com.raphael.healthcaredesignpatterns.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
