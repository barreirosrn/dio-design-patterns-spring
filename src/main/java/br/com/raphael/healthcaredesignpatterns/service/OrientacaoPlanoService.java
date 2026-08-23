package br.com.raphael.healthcaredesignpatterns.service;

import br.com.raphael.healthcaredesignpatterns.strategy.OrientacaoPlanoStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrientacaoPlanoService {

    private final List<OrientacaoPlanoStrategy> strategies;

    public OrientacaoPlanoService(List<OrientacaoPlanoStrategy> strategies) {
        this.strategies = strategies;
    }

    public String gerar(String tipoPlano, String nomePaciente) {
        return strategies.stream()
                .filter(strategy -> strategy.tipo().equalsIgnoreCase(tipoPlano))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Tipo de plano inválido. Use BASICO, PREMIUM ou PREVENTIVO."
                ))
                .gerarOrientacao(nomePaciente);
    }
}
