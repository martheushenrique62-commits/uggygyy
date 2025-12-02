package Ex1;
import java.util.ArrayList;
public class Ex1Curso {

    protected int codigo, cargaHoraria, sala;
    protected String nome, nomeProfessor;
    protected double valorCurso;
    protected ArrayList<Ex1Aluno> alunos;

    public Ex1Curso(int cod, int ch, int sala, String n, String nP, double v, ArrayList<Ex1Aluno> alunos) {
        this.codigo = cod;
        this.cargaHoraria = ch;
        this.sala = sala;
        this.nome = n;
        this.nomeProfessor = nP;
        this.valorCurso = v;
        this.alunos = alunos;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Ex1Aluno> getAlunos() {
        return alunos;
    }

    @Override
    public String toString() {
        return "Curso: " + nome +
                "\nProfessor: " + nomeProfessor +
                "\nSala: " + sala +
                "\nCarga Horária: " + cargaHoraria +
                "\nValor: R$ " + valorCurso +
                "\nTotal de Alunos: " + alunos.size();
    }
}