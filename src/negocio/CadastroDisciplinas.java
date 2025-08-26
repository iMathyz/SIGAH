package negocio;

import dados.RepositorioDisciplinas;
import classes.Disciplina;
import excecoes.DadosInvalidosException;
import excecoes.EntidadeJaExistenteException;
import excecoes.EntidadeNaoEncontradaException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastroDisciplinas {
    private RepositorioDisciplinas repositorioDisciplinas;
    private List<Disciplina> disciplinas;

    public CadastroDisciplinas(RepositorioDisciplinas repositorio) {
        this.repositorioDisciplinas = repositorio;
        try {
            this.disciplinas = this.repositorioDisciplinas.carregar();
        } catch (IOException | ClassNotFoundException e) {
            this.disciplinas = new ArrayList<>();
            System.err.println("AVISO: Não foi possível carregar dados das disciplinas. Iniciando com lista vazia.");
        }
    }

    public void cadastrar(Disciplina disciplina) throws EntidadeJaExistenteException, DadosInvalidosException {
        if (disciplina == null || disciplina.getNome() == null || disciplina.getNome().trim().isEmpty()) {
            throw new DadosInvalidosException("Os dados da disciplina não podem ser nulos ou vazios.");
        }
        for (Disciplina d : this.disciplinas) {
            if (d.getNome().equalsIgnoreCase(disciplina.getNome())) {
                throw new EntidadeJaExistenteException("A disciplina '" + disciplina.getNome() + "' já existe.");
            }
        }
        this.disciplinas.add(disciplina);
    }

    public Disciplina buscar(String nome) throws EntidadeNaoEncontradaException {
        for (Disciplina d : this.disciplinas) {
            if (d.getNome().equalsIgnoreCase(nome)) {
                return d;
            }
        }
        throw new EntidadeNaoEncontradaException("A disciplina '" + nome + "' não foi encontrada.");
    }

    public List<Disciplina> listarTodos() {
        return new ArrayList<>(this.disciplinas);
    }

    public void salvarDados() throws IOException {
        this.repositorioDisciplinas.salvar(this.disciplinas);
    }
}
