package org.example;

import java.time.LocalDate;
import java.time.Period;

public abstract class Beneficiario {

    private final String cpf;
    private String nome;
    private LocalDate dataNascimento;

    public Beneficiario(String cpf, String nome, LocalDate dataNascimento) {
        this.cpf = cpf;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    protected double calcularMensalidadeBase() {

        int idade = getIdade();

        if (idade <= 18) {
            return 180.0;
        }

        if (idade <= 59) {
            return 340.0;
        }

        return 620.0;
    }

    public abstract double calcularMensalidade();

    public boolean podeUsarCobertura(TipoCobertura tipo) {

        return tipo != TipoCobertura.Internacao;
    }

    public EventoCobertura acionarCobertura(TipoCobertura tipo) {

        if (!podeUsarCobertura(tipo)) {
            throw new IllegalArgumentException(
                    "Cobertura nao permitida para este beneficiario."
            );
        }

        return new EventoCobertura(tipo, this);
    }
}