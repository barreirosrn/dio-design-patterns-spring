package br.com.raphael.healthcaredesignpatterns.strategy;

import org.springframework.stereotype.Component;

@Component
public class PlanoBasicoStrategy implements OrientacaoPlanoStrategy {

    @Override
    public String tipo() {
        return "BASICO";
    }

    @Override
    public String gerarOrientacao(String nomePaciente) {
        return "Paciente " + nomePaciente + ": acompanhamento padrão e retorno conforme necessidade.";
    }
}
