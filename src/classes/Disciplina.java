package classes;

import java.io.Serializable;
import java.util.Objects;

public class Disciplina implements Serializable {
    private String nome;
    private String descricao;
    private Sala salaDeAula;

    public Disciplina(String nome, String descricao, Sala salaDeAula) {
        this.nome = nome;
        this.descricao = descricao;
        this.salaDeAula = salaDeAula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Sala getSalaDeAula() {
        return salaDeAula;
    }

    public void setSalaDeAula(Sala salaDeAula) {
        this.salaDeAula = salaDeAula;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Disciplina that = (Disciplina) o;
        return Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nome);
    }
}
