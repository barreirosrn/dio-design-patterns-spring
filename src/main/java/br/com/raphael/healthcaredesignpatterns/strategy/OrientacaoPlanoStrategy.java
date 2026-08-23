package br.com.raphael.healthcaredesignpatterns.strategy;

public interface OrientacaoPlanoStrategy {

    String tipo();

    String gerarOrientacao(String nomePaciente);
}
