package dados;

import java.io.IOException;
import java.util.List;
import classes.Sala;

public interface RepositorioSalas {
    void salvar(List<Sala> salas) throws IOException;
    List<Sala> carregar() throws IOException, ClassNotFoundException;
}
