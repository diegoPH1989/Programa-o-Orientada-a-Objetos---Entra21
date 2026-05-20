package org.example;

import java.time.LocalDate;

public class EventoCobertura{

    private LocalDate data;
    private TipoCobertura tipo;
    private Beneficiario beneficiario;

    public EventoCobertura(TipoCobertura tipo, Beneficiario beneficiario) {

        this.data = LocalDate.now();
        this.tipo = tipo;
        this.beneficiario = beneficiario;
    }

    @Override
    public String toString() {

        return "EventoCobertura{" +
                "data=" + data +
                ", tipo=" + tipo +
                ", beneficiario=" + beneficiario.getNome() +
                '}';
    }
}