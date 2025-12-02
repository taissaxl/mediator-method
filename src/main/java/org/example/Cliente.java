package org.example;

public class Cliente extends Pessoa {

    public Cliente() {
        super("Cliente", new CentralAtendimentoPetshop());
    }

    @Override
    public String receberMensagem(String mensagem) {
        return mensagem;
    }

    public String elogiarSecretario(String msg) {
        return mediator.processarElogio(msg);
    }

    public String reclamarSecretario(String msg) {
        return mediator.processarReclamacao(msg);
    }

    public String sugerirSecretario(String msg) {
        return mediator.processarSugestao(msg);
    }
}