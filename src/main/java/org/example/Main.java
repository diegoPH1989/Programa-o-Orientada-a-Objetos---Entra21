package org.example;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Titular titular = new Titular(
                "11111111111",
                "Dirceu Cunha",
                LocalDate.of(1964, 5, 10)
        );

        Dependente filho = new Dependente(
                "22222222222",
                "Diego Cunha",
                LocalDate.of(2010, 3, 15),
                titular,
                Parentesco.Filho
        );

        Dependente conjuge = new Dependente(
                "33333333333",
                "Deise Cunha",
                LocalDate.of(1967, 8, 20),
                titular,
                Parentesco.Conjuge
        );

        titular.adicionarDependente(filho);
        titular.adicionarDependente(conjuge);

        titular.emitirResumoContrato();

        System.out.println("\n--- Coberturas ---");

        EventoCobertura evento1 =
                titular.acionarCobertura(TipoCobertura.Internacao);

        System.out.println(evento1);

        EventoCobertura evento2 =
                filho.acionarCobertura(TipoCobertura.Consulta);

        System.out.println(evento2);

        try {

            filho.acionarCobertura(TipoCobertura.Internacao);

        } catch (Exception e) {

            System.out.println(
                    "Erro: " + e.getMessage()
            );
        }

        System.out.println("\n--- Aposentado ---");

        Aposentado aposentado = new Aposentado(
                "44444444444",
                "João Souza",
                LocalDate.of(1950, 1, 1)
        );
        System.out.println();
        System.out.println(
                "Mensalidade aposentado: R$ " +
                        aposentado.calcularMensalidade()
        );
    }
}