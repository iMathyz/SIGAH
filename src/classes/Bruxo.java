package classes;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;

public abstract class Bruxo implements Serializable {
    private final String nome;
    private final LocalDate dataNascimento;
    private final Varinha varinha;

    public Bruxo(String nome, LocalDate dataNascimento, Varinha varinha) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.varinha = varinha;
    }

    public int getIdade() {
        return Period.between(this.dataNascimento, LocalDate.now()).getYears();
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public Varinha getVarinha() {
        return this.varinha;
    }
}
