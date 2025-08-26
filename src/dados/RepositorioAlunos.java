package dados;

import java.io.IOException;
import java.util.List;
import classes.Aluno;

public interface RepositorioAlunos {
    void salvar(List<Aluno> alunos) throws IOException;
    List<Aluno> carregar() throws IOException, ClassNotFoundException;
}
