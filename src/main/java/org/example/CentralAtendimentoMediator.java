package org.example;

public interface CentralAtendimentoMediator {

    String processarElogio(String mensagem);

    String processarReclamacao(String mensagem);

    String processarSugestao(String mensagem);
}