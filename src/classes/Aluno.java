package classes;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aluno extends Bruxo implements Serializable {
    private final Casa casa;
    // Aviso para o futuro: quando for integrar o csv, terá que percorrer o arquivo para encontrar o maior número de matrícula.
    private static int proximoNumeromatricula = 1;
    private final String matricula;
    private final int anoLetivo;
    private final List<DesempenhoDisciplina> historicoDisciplinas;

    public Aluno(String nome, LocalDate dataNascimento, Varinha varinha, Casa casa, int anoLetivo) {
        super(nome, dataNascimento, varinha);
        this.casa = casa;
        this.anoLetivo = anoLetivo;
        this.historicoDisciplinas = new ArrayList<>();

        this.matricula = String.format("%08d", proximoNumeromatricula); // na primeira execução, "00000001"
        proximoNumeromatricula++;
    }

    public boolean adicionarNotaEmDisciplina(String nomeDisciplina, double novaNota) {
        for (DesempenhoDisciplina desempenho : this.historicoDisciplinas) {
            if (desempenho.getDisciplina().getNome().equalsIgnoreCase(nomeDisciplina)) {
                desempenho.adicionarNota(novaNota);
                return true;
            }
        }
        return false; // Retorna falso se o aluno não estiver matriculado na disciplina.
    }

    public Casa getCasa() {
        return casa;
    }

    public int getAnoLetivo() {
        return anoLetivo;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public boolean matricularEmDisciplina(Disciplina disciplina) {
        boolean jaMatriculado = historicoDisciplinas.stream().
                anyMatch(desempenho->desempenho.getDisciplina().equals(disciplina));
        if (!jaMatriculado) {
            this.historicoDisciplinas.add(new DesempenhoDisciplina(disciplina));
            return true;
        }
        return false;
    }

    public String exibirBoletim() {
        StringBuilder boletim = new StringBuilder();
        boletim.append("--- Boletim do Aluno: ").append(getNome()).append(" ---\n");
        boletim.append("Matrícula: ").append(getMatricula()).append("\n\n");

        if (historicoDisciplinas.isEmpty()) {
            boletim.append("O aluno não está matriculado em nenhuma disciplina.");
        } else {
            for (DesempenhoDisciplina desempenho : historicoDisciplinas) {
                boletim.append("Disciplina: ").append(desempenho.getDisciplina().getNome()).append("\n");
                boletim.append(String.format("  - Média Final: %.2f\n", desempenho.getMedia()));
                boletim.append("  - Notas: ").append(desempenho.getNotasIndividuais()).append("\n");
            }
        }
        return boletim.toString();
    }



}
