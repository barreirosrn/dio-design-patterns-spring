package br.com.raphael.healthcaredesignpatterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class PlanoPremiumStrategy implements OrientacaoPlanoStrategy {

    @Override
    public String tipo() {
        return "PREMIUM";
    }

    @Override
    public String gerarOrientacao(String nomePaciente) {
        return "Paciente " + nomePaciente + ": acompanhamento prioritário e retorno programado.";
    }
}
