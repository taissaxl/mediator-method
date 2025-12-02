package org.example;

import java.util.ArrayList;
import java.util.List;

public class CentralAtendimentoPetshop implements CentralAtendimentoMediator {

    private Secretario secretario;

    public CentralAtendimentoPetshop() {
        this.secretario = new Secretario("Carlos", this);
    }

    @Override
    public String processarElogio(String mensagem) {
        return secretario.responderElogio(mensagem);
    }

    @Override
    public String processarReclamacao(String mensagem) {
        return secretario.responderReclamacao(mensagem);
    }

    @Override
    public String processarSugestao(String mensagem) {
        return secretario.responderSugestao(mensagem);
    }
}
