package Ex1;
import java.util.ArrayList;
public class Ex1CursoEspecializacao extends Ex1Curso {

    private boolean latoSensu;
    private double adicionalDiploma;

    public Ex1CursoEspecializacao(int cod, int ch, int sala, String n, String nP,
                               double v, ArrayList<Ex1Aluno> alunos, boolean lS) {
        super(cod, ch, sala, n, nP, v, alunos);
        this.latoSensu = lS;
        setAdicionalDiploma();
    }

    public void setAdicionalDiploma() {
        int qtd = alunos.size();

        if (qtd <= 10)
            adicionalDiploma = qtd * 25;
        else if (qtd <= 30)
            adicionalDiploma = qtd * 20;
        else
            adicionalDiploma = qtd * 18;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Especialização" +
                "\nAdicional Diploma: R$ " + adicionalDiploma;
    }
}