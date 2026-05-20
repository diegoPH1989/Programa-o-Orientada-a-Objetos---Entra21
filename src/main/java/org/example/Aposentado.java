package org.example;

import java.time.LocalDate;

public class Aposentado extends Titular {

    public Aposentado(
            String cpf,
            String nome,
            LocalDate dataNascimento
    ) {

        super(cpf, nome, dataNascimento);
    }

    @Override
    public double calcularMensalidade() {

        double valorBase = calcularMensalidadeBase();

        return valorBase * 0.8;
    }
}
