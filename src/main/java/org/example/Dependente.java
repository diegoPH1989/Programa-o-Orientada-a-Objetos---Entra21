package org.example;

import java.time.LocalDate;

public class Dependente extends Beneficiario {

    private Titular titular;
    private Parentesco parentesco;

    public Dependente(
            String cpf,
            String nome,
            LocalDate dataNascimento,
            Titular titular,
            Parentesco parentesco
    ) {

        super(cpf, nome, dataNascimento);

        if (titular == null) {
            throw new IllegalArgumentException(
                    "Dependente deve possuir um titular."
            );
        }

        this.titular = titular;
        this.parentesco = parentesco;
    }

    public Parentesco getParentesco() {
        return parentesco;
    }

    @Override
    public double calcularMensalidade() {
        return calcularMensalidadeBase() * 0.7;
    }
}