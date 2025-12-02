package Ex1;
public class Ex1Aluno {

    private int codigo, idade;
    private String nome, cpf, endereco;
    private boolean sexo;
    private Ex1Notas notas;

    public Ex1Aluno(int cod, int i, String n, String cpf, String end, boolean s, Ex1Notas nT) {
        this.codigo = cod;
        this.idade = i;
        this.nome = n;
        this.cpf = cpf;
        this.endereco = end;
        this.sexo = s;
        this.notas = nT;
    }

    public String getSituacao() {
        return notas.getMedia() >= 6 ? "Aprovado" : "Reprovado";
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public Ex1Notas getNotas() { return notas; }

    @Override
    public String toString() {
        return "Aluno: " + nome +
                "\nCPF: " + cpf +
                "\nIdade: " + idade +
                "\nSituação: " + getSituacao() +
                "\n" + notas;
    }
}