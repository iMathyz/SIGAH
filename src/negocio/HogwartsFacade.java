package negocio;

import dados.*;
import excecoes.*;
import classes.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class HogwartsFacade {
    private CadastroAlunos cadastroAlunos;
    private CadastroProfessores cadastroProfessores;
    private CadastroDisciplinas cadastroDisciplinas;
    private CadastroSalas cadastroSalas;

    public HogwartsFacade() {
        this.cadastroAlunos = new CadastroAlunos(new RepositorioAlunosSerializado());
        this.cadastroProfessores = new CadastroProfessores(new RepositorioProfessoresSerializado());
        this.cadastroDisciplinas = new CadastroDisciplinas(new RepositorioDisciplinasSerializado());
        this.cadastroSalas = new CadastroSalas(new RepositorioSalasSerializado());
    }

    // Métodos de alunos:

    public void cadastrarAluno(String nome, LocalDate dataNascimento, Varinha varinha, Casa casa, int anoLetivo) {
        try {
            Aluno novoAluno = new Aluno(nome, dataNascimento, varinha, casa, anoLetivo);
            this.cadastroAlunos.cadastrar(novoAluno);
            System.out.println("Aluno " + nome + " cadastrado com sucesso! Matrícula: " + novoAluno.getMatricula());
        } catch (EntidadeJaExistenteException | DadosInvalidosException e) {
            System.err.println("Erro ao cadastrar aluno: " + e.getMessage());
        }
    }

    public List<Aluno> listarTodosAlunos() {
        return this.cadastroAlunos.listarTodos();
    }

    public String exibirBoletimAluno(String matricula) {
        try {
            return this.cadastroAlunos.buscar(matricula).exibirBoletim();
        } catch (EntidadeNaoEncontradaException e) {
            return "Erro ao gerar boletim: " + e.getMessage();
        }
    }

    public List<Aluno> listarAlunosPorCasa(Casa casa) {
        return this.cadastroAlunos.listarPorCasa(casa);
    }

    // Métodos de professores:

    public void cadastrarProfessor(String nome, LocalDate dataNascimento, Varinha varinha, String nomeDisciplina) {
        try {
            Disciplina disciplina = this.cadastroDisciplinas.buscar(nomeDisciplina);
            Professor novoProfessor = new Professor(nome, dataNascimento, varinha, disciplina);
            this.cadastroProfessores.cadastrar(novoProfessor);
            System.out.println("Professor " + nome + " cadastrado com sucesso!");
        } catch (EntidadeNaoEncontradaException | EntidadeJaExistenteException | DadosInvalidosException e) {
            System.err.println("Erro ao cadastrar professor: " + e.getMessage());
        }
    }
    public List<Professor> listarTodosProfessores() {
        return this.cadastroProfessores.listarTodos();
    }

    // Métodos de salas:

    public void cadastrarSala(String nome, String localizacao, int capacidade) {
        try {
            Sala novaSala = new Sala(nome, capacidade);
            this.cadastroSalas.cadastrar(novaSala);
            System.out.println("Sala '" + nome + "' cadastrada com sucesso!");
        } catch (EntidadeJaExistenteException | DadosInvalidosException e) {
            System.err.println("Erro ao cadastrar sala: " + e.getMessage());
        }
    }
    public List<Sala> listarTodasSalas() {
        return this.cadastroSalas.listarTodos();
    }

    // Métodos de disciplinas:

    public void cadastrarDisciplina(String nome, String descricao, String nomeSala) {
        try {
            Sala sala = this.cadastroSalas.buscar(nomeSala);
            Disciplina novaDisciplina = new Disciplina(nome, descricao, sala);
            this.cadastroDisciplinas.cadastrar(novaDisciplina);
            System.out.println("Disciplina '" + nome + "' cadastrada com sucesso!");
        } catch (EntidadeNaoEncontradaException | EntidadeJaExistenteException | DadosInvalidosException e) {
            System.err.println("Erro ao cadastrar disciplina: " + e.getMessage());
        }
    }
    public List<Disciplina> listarTodasDisciplinas() {
        return this.cadastroDisciplinas.listarTodos();
    }

    // Métodos de operações complexas:

    public void matricularAlunoEmDisciplina(String matriculaAluno, String nomeDisciplina) {
        try {
            Aluno aluno = this.cadastroAlunos.buscar(matriculaAluno);
            Disciplina disciplina = this.cadastroDisciplinas.buscar(nomeDisciplina);
            if (aluno.matricularEmDisciplina(disciplina)) {
                System.out.println("Matrícula de " + aluno.getNome() + " em " + disciplina.getNome() + " realizada!");
            } else {
                System.out.println("Aviso: Aluno já estava matriculado nesta disciplina.");
            }
        } catch (EntidadeNaoEncontradaException e) {
            System.err.println("Erro na matrícula: " + e.getMessage());
        }
    }

    public void adicionarNota(String matriculaAluno, String nomeDisciplina, double nota) {
        try {
            Aluno aluno = this.cadastroAlunos.buscar(matriculaAluno);
            if (nota < 0 || nota > 10) throw new DadosInvalidosException("A nota deve ser entre 0 e 10.");

            if (aluno.adicionarNotaEmDisciplina(nomeDisciplina, nota)) {
                System.out.println("Nota adicionada para " + aluno.getNome() + " em " + nomeDisciplina + ".");
            } else {
                throw new OperacaoInvalidaException("O aluno não está matriculado em " + nomeDisciplina + ".");
            }
        } catch (EntidadeNaoEncontradaException | DadosInvalidosException | OperacaoInvalidaException e) {
            System.err.println("Erro ao adicionar nota: " + e.getMessage());
        }
    }

    // Metodo de persistência geral:

    public void salvarTodoSistema() {
        try {
            this.cadastroAlunos.salvarDados();
            this.cadastroProfessores.salvarDados();
            this.cadastroDisciplinas.salvarDados();
            this.cadastroSalas.salvarDados();
            System.out.println("Dados do sistema salvos com sucesso!");
        } catch (IOException e) {
            System.err.println("ERRO CRÍTICO AO SALVAR DADOS: " + e.getMessage());
        }
    }

}
