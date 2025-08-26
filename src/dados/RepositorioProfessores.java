package dados;

import java.io.IOException;
import java.util.List;
import classes.Professor;

public interface RepositorioProfessores {
    void salvar(List<Professor> professores) throws IOException;
    List<Professor> carregar() throws IOException, ClassNotFoundException;
}
