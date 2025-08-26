package classes;

import java.io.Serializable;
import java.time.LocalDate;

public class Professor extends Bruxo implements Serializable {
    private Disciplina disciplinaLecionada;

    public Professor(String nome, LocalDate dataNascimento, Varinha varinha, Disciplina disciplinaLecionada) {
        super(nome, dataNascimento, varinha);
    }

    public Disciplina getDisciplinaLecionada() {
        return disciplinaLecionada;
    }

    public void setDisciplinaLecionada(Disciplina disciplinaLecionada) {
        this.disciplinaLecionada = disciplinaLecionada;
    }

}
