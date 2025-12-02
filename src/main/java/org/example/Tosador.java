package org.example;

public class Tosador extends Pessoa {

    public Tosador(String nome, CentralAtendimentoMediator mediator) {
        super(nome, mediator);
    }

    @Override
    public String receberMensagem(String mensagem) {
        return mensagem;
    }

    public String receberElogio(String mensagem) {
        return "O Tosador agradece a mensagem: " + mensagem;
    }

    public String receberReclamacao(String mensagem) {
        return "O Tosador vai procurar melhorar o serviço da reclamação: " + mensagem;
    }

    public String receberSugestao(String mensagem) {
        return "O Tosador vai analisar a sugestão: " + mensagem;
    }
}