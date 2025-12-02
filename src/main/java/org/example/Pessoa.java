package org.example;

public abstract class Pessoa {

    protected CentralAtendimentoMediator mediator;
    protected String nome;

    public Pessoa(String nome, CentralAtendimentoMediator mediator) {
        this.nome = nome;
        this.mediator = mediator;
    }

    public abstract String receberMensagem(String mensagem);
}