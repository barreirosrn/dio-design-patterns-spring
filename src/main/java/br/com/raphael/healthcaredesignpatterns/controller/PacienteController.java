package br.com.raphael.healthcaredesignpatterns.controller;

import br.com.raphael.healthcaredesignpatterns.facade.PacienteFacade;
import br.com.raphael.healthcaredesignpatterns.model.Paciente;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteFacade facade;

    public PacienteController(PacienteFacade facade) {
        this.facade = facade;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente criar(@Valid @RequestBody Paciente paciente) {
        return facade.criar(paciente);
    }

    @GetMapping
    public List<Paciente> listar() {
        return facade.listar();
    }

    @GetMapping("/{id}")
    public Paciente buscarPorId(@PathVariable Long id) {
        return facade.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Paciente atualizar(@PathVariable Long id,
                              @Valid @RequestBody Paciente paciente) {
        return facade.atualizar(id, paciente);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        facade.excluir(id);
    }
}
