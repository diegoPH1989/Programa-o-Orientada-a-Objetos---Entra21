package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Titular extends Beneficiario {

    private List<Dependente> dependentes = new ArrayList<>();

    public Titular(String cpf, String nome, LocalDate dataNascimento) {
        super(cpf, nome, dataNascimento);
    }

    @Override
    public double calcularMensalidade() {
        return calcularMensalidadeBase();
    }

    @Override
    public boolean podeUsarCobertura(TipoCobertura tipo) {
        return true;
    }

    public void adicionarDependente(Dependente dependente) {

        if (dependentes.size() >= 3) {
            throw new IllegalArgumentException(
                    "Titular já possui 3 dependentes."
            );
        }

        if (dependente.getParentesco() == Parentesco.Filho &&
                dependente.getIdade() > 24) {

            throw new IllegalArgumentException(
                    "Filhos dependentes devem ter até 24 anos."
            );
        }

        dependentes.add(dependente);
    }

    public List<Dependente> getDependentes() {
        return List.copyOf(dependentes);
    }

    public double calcularTotalMensal() {

        double total = calcularMensalidade();

        for (Dependente d : dependentes) {
            total += d.calcularMensalidade();
        }

        return total;
    }

    public void emitirResumoContrato() {

        System.out.println("===== RESUMO CONTRATO =====");

        System.out.println("Titular:");
        System.out.println(getNome() + " - CPF: " + getCpf());

        System.out.println("\nDependentes:");

        for (Dependente d : dependentes) {
            System.out.println(
                    d.getNome() +
                            " - CPF: " + d.getCpf()
            );
        }

        System.out.println(
                "\nValor total mensal: R$ " +
                        calcularTotalMensal()
        );
    }
}
