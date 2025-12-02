package Ex1;
import java.util.ArrayList;
public class Ex1CursoMestrado extends Ex1Curso {

    private boolean strictoSensu;
    private double adicionalDiploma;

    public Ex1CursoMestrado(int cod, int ch, int sala, String n, String nP,
                         double v, ArrayList<Ex1Aluno> alunos, boolean sS) {

        super(cod, ch, sala, n, nP, v, alunos);
        this.strictoSensu = sS;
        setAdicionalDiploma();
    }

    public void setAdicionalDiploma() {
        int qtd = alunos.size();

        if (qtd <= 5)
            adicionalDiploma = qtd * 45;

        else if (qtd <= 15)
            adicionalDiploma = qtd * 43;

        else if (qtd <= 30)
            adicionalDiploma = qtd * 40;

        else
            adicionalDiploma = qtd * 36;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo: Mestrado" +
                "\nAdicional Diploma: R$ " + adicionalDiploma;
    }
}