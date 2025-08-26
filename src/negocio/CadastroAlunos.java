package negocio;

import dados.RepositorioAlunos;
import classes.Aluno;
import classes.Casa;
import excecoes.DadosInvalidosException;
import excecoes.EntidadeJaExistenteException;
import excecoes.EntidadeNaoEncontradaException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastroAlunos {
    private RepositorioAlunos repositorioAlunos;
    private List<Aluno> alunos;

    public CadastroAlunos(RepositorioAlunos repositorio) {
        this.repositorioAlunos = repositorio;
        try {
            this.alunos = this.repositorioAlunos.carregar();
        } catch (IOException | ClassNotFoundException e) {
            this.alunos = new ArrayList<>();
            System.err.println("AVISO: Não foi possível carregar os dados dos alunos. Iniciando com uma lista vazia.");
        }
    }

    public void cadastrar(Aluno aluno) throws EntidadeJaExistenteException, DadosInvalidosException {
        if (aluno == null || aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new DadosInvalidosException("Os dados do aluno não podem ser nulos ou vazios.");
        }
        // A matrícula é gerada automaticamente, então a unicidade é garantida pelo contador estático.
        this.alunos.add(aluno);
    }

    public Aluno buscar(String matricula) throws EntidadeNaoEncontradaException {
        for (Aluno a : this.alunos) {
            if (a.getMatricula().equals(matricula)) {
                return a;
            }
        }
        throw new EntidadeNaoEncontradaException("Aluno com a matrícula " + matricula + " não foi encontrado.");
    }

    public List<Aluno> listarTodos() {
        return new ArrayList<>(this.alunos);
    }

    public void salvarDados() throws IOException {
        this.repositorioAlunos.salvar(this.alunos);
    }

    public List<Aluno> listarPorCasa(Casa casa) {
        List<Aluno> alunosDaCasa = new ArrayList<>();
        for (Aluno aluno : this.alunos) {
            if (aluno.getCasa() == casa) {
                alunosDaCasa.add(aluno);
            }
        }
        return alunosDaCasa;
    }

}
