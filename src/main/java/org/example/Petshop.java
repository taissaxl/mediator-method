package org.example;

public class Petshop {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        System.out.println(cliente.elogiarSecretario("Ótimo atendimento"));
        System.out.println(cliente.reclamarSecretario("Lentidão no atendimento"));
        System.out.println(cliente.sugerirSecretario("Ampliar horário de funcionamento"));
    }
}
