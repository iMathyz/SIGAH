package dados;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import classes.Professor;

public class RepositorioProfessoresSerializado implements RepositorioProfessores {
    private final String NOME_ARQUIVO = "professores.dat";

    @Override
    public void salvar(List<Professor> professores) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(professores);
        }
    }

    @Override
    public List<Professor> carregar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (List<Professor>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>(); // Arquivo não encontrado, retorna lista vazia.
        }
    }
}
