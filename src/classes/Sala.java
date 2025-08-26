package classes;

import java.io.Serializable;
import java.util.Objects;

public class Sala implements Serializable {
    private String nome; // exemplo: Masmorras, Sala-7B, Estufa, etc.
    private int capacidade;

    public Sala(String nome, int capacidade) {
        this.nome = nome;
        this.capacidade = capacidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Sala sala = (Sala) o;
        return Objects.equals(nome, sala.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }
}
