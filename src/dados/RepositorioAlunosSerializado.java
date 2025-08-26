package dados;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import classes.Aluno;

public class RepositorioAlunosSerializado implements RepositorioAlunos {
    private final String NOME_ARQUIVO = "alunos.dat";

    @Override
    public void salvar(List<Aluno> alunos) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(alunos);
        }
    }

    @Override
    public List<Aluno> carregar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (List<Aluno>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>(); // Arquivo não encontrado, retorna lista vazia.
        }
    }
}
