package br.com.raphael.healthcaredesignpatterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class PlanoPreventivoStrategy implements OrientacaoPlanoStrategy {

    @Override
    public String tipo() {
        return "PREVENTIVO";
    }

    @Override
    public String gerarOrientacao(String nomePaciente) {
        return "Paciente " + nomePaciente + ": foco em prevenção, educação em saúde e acompanhamento periódico.";
    }
}
