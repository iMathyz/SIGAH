package dados;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import classes.Sala;

public class RepositorioSalasSerializado implements RepositorioSalas {

    private final String NOME_ARQUIVO = "salas.dat";

    @Override
    public void salvar(List<Sala> salas) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_ARQUIVO))) {
            oos.writeObject(salas);
        }
    }

    @Override
    public List<Sala> carregar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_ARQUIVO))) {
            return (List<Sala>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>(); // Arquivo não encontrado, retorna lista vazia.
        }
    }
}
