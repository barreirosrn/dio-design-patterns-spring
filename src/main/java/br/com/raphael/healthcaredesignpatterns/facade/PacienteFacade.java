package br.com.raphael.healthcaredesignpatterns.facade;

import br.com.raphael.healthcaredesignpatterns.model.Paciente;
import br.com.raphael.healthcaredesignpatterns.repository.PacienteRepository;
import br.com.raphael.healthcaredesignpatterns.service.OrientacaoPlanoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteFacade {

    private final PacienteRepository repository;
    private final OrientacaoPlanoService orientacaoPlanoService;

    public PacienteFacade(PacienteRepository repository,
                          OrientacaoPlanoService orientacaoPlanoService) {
        this.repository = repository;
        this.orientacaoPlanoService = orientacaoPlanoService;
    }

    public Paciente criar(Paciente paciente) {
        paciente.setId(null);
        paciente.setOrientacao(
                orientacaoPlanoService.gerar(paciente.getTipoPlano(), paciente.getNome())
        );
        return repository.save(paciente);
    }

    public List<Paciente> listar() {
        return repository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente não encontrado."));
    }

    public Paciente atualizar(Long id, Paciente dados) {
        Paciente existente = buscarPorId(id);

        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setTipoPlano(dados.getTipoPlano());
        existente.setOrientacao(
                orientacaoPlanoService.gerar(dados.getTipoPlano(), dados.getNome())
        );

        return repository.save(existente);
    }

    public void excluir(Long id) {
        Paciente existente = buscarPorId(id);
        repository.delete(existente);
    }
}
