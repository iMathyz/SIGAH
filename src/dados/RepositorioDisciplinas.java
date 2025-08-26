package dados;

import java.io.IOException;
import java.util.List;
import classes.Disciplina;

public interface RepositorioDisciplinas {
    void salvar(List<Disciplina> disciplinas) throws IOException;
    List<Disciplina> carregar() throws IOException, ClassNotFoundException;
}
