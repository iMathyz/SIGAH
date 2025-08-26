package negocio;

import dados.RepositorioProfessores;
import classes.Professor;
import excecoes.DadosInvalidosException;
import excecoes.EntidadeJaExistenteException;
import excecoes.EntidadeNaoEncontradaException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastroProfessores {
    private RepositorioProfessores repositorioProfessores;
    private List<Professor> professores;

    public CadastroProfessores(RepositorioProfessores repositorio) {
        this.repositorioProfessores = repositorio;
        try {
            this.professores = this.repositorioProfessores.carregar();
        } catch (IOException | ClassNotFoundException e) {
            this.professores = new ArrayList<>();
            System.err.println("AVISO: Não foi possível carregar os dados dos professores. Iniciando com lista vazia.");
        }
    }

    public void cadastrar(Professor professor) throws EntidadeJaExistenteException, DadosInvalidosException {
        if (professor == null || professor.getNome() == null || professor.getNome().trim().isEmpty()) {
            throw new DadosInvalidosException("Os dados do professor não podem ser nulos ou vazios.");
        }
        // Para este projeto, vamos considerar o nome do professor como único.
        for (Professor p : this.professores) {
            if (p.getNome().equalsIgnoreCase(professor.getNome())) {
                throw new EntidadeJaExistenteException("Professor com o nome '" + professor.getNome() + "' já existe.");
            }
        }
        this.professores.add(professor);
    }

    public Professor buscar(String nome) throws EntidadeNaoEncontradaException {
        for (Professor p : this.professores) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        throw new EntidadeNaoEncontradaException("Professor com o nome '" + nome + "' não foi encontrado.");
    }

    public List<Professor> listarTodos() {
        return new ArrayList<>(this.professores);
    }

    public void salvarDados() throws IOException {
        this.repositorioProfessores.salvar(this.professores);
    }


}
