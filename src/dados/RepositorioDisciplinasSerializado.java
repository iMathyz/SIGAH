package dados;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import classes.Disciplina;

public class RepositorioDisciplinasSerializado implements RepositorioDisciplinas {

    private final String NOME_ARQUIVO = "disciplinas.dat";

    @Override
    public void salvar(List<Disciplina> disciplinas) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(disciplinas);
        }
    }

    @Override
    public List<Disciplina> carregar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (List<Disciplina>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>(); // Arquivo não encontrado, retorna lista vazia.
        }
    }
}
