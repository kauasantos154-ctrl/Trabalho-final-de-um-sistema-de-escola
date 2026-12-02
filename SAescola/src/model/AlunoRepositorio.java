
package model;

import model.Aluno;
import java.util.ArrayList;

public class AlunoRepositorio {

    private static final AlunoRepositorio instancia = new AlunoRepositorio();

    private ArrayList<Aluno> listaAlunos = new ArrayList<>();

    private AlunoRepositorio() {
    }

    public static AlunoRepositorio getInstancia() {
        return instancia;
    }

    public void adicionar(Aluno aluno) {
        aluno.setId(listaAlunos.size() + 1);
        listaAlunos.add(aluno);
    }

    public ArrayList<Aluno> listarTodos() {
        return listaAlunos;
    }

    public Aluno buscarPorId(int id) {

        for (Aluno aluno : listaAlunos) {

            if (aluno.getId() == id) {
                return aluno;
            }
        }

        return null;
    }

    public void excluir(int id) {

        Aluno aluno = buscarPorId(id);

        if (aluno != null) {
            listaAlunos.remove(aluno);
        }
    }

    public void atualizar(Aluno alunoAtualizado) {

        for (int i = 0; i < listaAlunos.size(); i++) {

            if (listaAlunos.get(i).getId() == alunoAtualizado.getId()) {
                listaAlunos.set(i, alunoAtualizado);
                break;
            }
        }
    }
}
