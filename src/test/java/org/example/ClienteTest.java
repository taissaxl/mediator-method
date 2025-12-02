package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveElogiarSecretario() {
        Cliente cliente = new Cliente();
        assertEquals(
                "O Secretário agradece a mensagem: Ótimo atendimento",
                cliente.elogiarSecretario("Ótimo atendimento")
        );
    }

    @Test
    void deveReclamarSecretario() {
        Cliente cliente = new Cliente();
        assertEquals(
                "O Secretário vai procurar melhorar o serviço da reclamação: Lentidão no atendimento",
                cliente.reclamarSecretario("Lentidão no atendimento")
        );
    }

    @Test
    void deveSugerirSecretario() {
        Cliente cliente = new Cliente();
        assertEquals(
                "O Secretário vai analisar a sugestão: Ampliar horário funcionamento",
                cliente.sugerirSecretario("Ampliar horário funcionamento")
        );
    }
}