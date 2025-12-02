package org.example;

public class Secretario extends Pessoa {

    public Secretario(String nome, CentralAtendimentoMediator mediator) {
        super(nome, mediator);
    }

    @Override
    public String receberMensagem(String mensagem) {
        return mensagem;
    }

    public String responderElogio(String mensagem) {
        return "O Secretário agradece a mensagem: " + mensagem;
    }

    public String responderReclamacao(String mensagem) {
        return "O Secretário vai procurar melhorar o serviço da reclamação: " + mensagem;
    }

    public String responderSugestao(String mensagem) {
        return "O Secretário vai analisar a sugestão: " + mensagem;
    }
}