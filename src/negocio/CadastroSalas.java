package negocio;

import dados.RepositorioSalas;
import classes.Sala;
import excecoes.DadosInvalidosException;
import excecoes.EntidadeJaExistenteException;
import excecoes.EntidadeNaoEncontradaException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CadastroSalas {
    private RepositorioSalas repositorioSalas;
    private List<Sala> salas;

    public CadastroSalas(RepositorioSalas repositorio) {
        this.repositorioSalas = repositorio;
        try {
            this.salas = this.repositorioSalas.carregar();
        } catch (IOException | ClassNotFoundException e) {
            this.salas = new ArrayList<>();
            System.err.println("AVISO: Não foi possível carregar dados das salas. Iniciando com lista vazia.");
        }
    }

    public void cadastrar(Sala sala) throws EntidadeJaExistenteException, DadosInvalidosException {
        if (sala == null || sala.getNome() == null || sala.getNome().trim().isEmpty()) {
            throw new DadosInvalidosException("Os dados da sala não podem ser nulos ou vazios.");
        }
        if (sala.getCapacidade() <= 0) {
            throw new DadosInvalidosException("A capacidade da sala deve ser um número positivo.");
        }
        for (Sala s : this.salas) {
            if (s.getNome().equalsIgnoreCase(sala.getNome())) {
                throw new EntidadeJaExistenteException("A sala '" + sala.getNome() + "' já existe.");
            }
        }
        this.salas.add(sala);
    }

    public Sala buscar(String nome) throws EntidadeNaoEncontradaException {
        for (Sala s : this.salas) {
            if (s.getNome().equalsIgnoreCase(nome)) {
                return s;
            }
        }
        throw new EntidadeNaoEncontradaException("A sala '" + nome + "' não foi encontrada.");
    }

    public List<Sala> listarTodos() {
        return new ArrayList<>(this.salas);
    }

    public void salvarDados() throws IOException {
        this.repositorioSalas.salvar(this.salas);
    }

}
