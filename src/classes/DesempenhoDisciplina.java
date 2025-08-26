package classes;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DesempenhoDisciplina implements Serializable {
    private Disciplina disciplina;
    private List<Double> notas;

    public DesempenhoDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
        this.notas = new ArrayList<>();
    }

    public void adicionarNota(double novaNota) {
        this.notas.add(novaNota);
    }

    public Disciplina getDisciplina() {
        return this.disciplina;
    }

    public double getMedia() {
        if(notas.isEmpty()) {
            return 0.0;
        }

        double soma = 0.0;

        for(Double nota : this.notas) {
            soma += nota;
        }

        return soma / this.notas.size();
    }

    public List<Double> getNotasIndividuais() {
        return new ArrayList<>(notas);
    }

}
