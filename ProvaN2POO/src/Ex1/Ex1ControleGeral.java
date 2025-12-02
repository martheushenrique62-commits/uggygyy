package Ex1;
import java.util.ArrayList;
import java.util.Scanner;
public class Ex1ControleGeral {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Ex1Aluno> alunos = new ArrayList<>();
    static ArrayList<Ex1Curso> cursos = new ArrayList<>();
    static ArrayList<Ex1CursoEspecializacao> especializacoes = new ArrayList<>();
    static ArrayList<Ex1CursoMestrado> mestrados = new ArrayList<>();

    public static void main(String[] args) {

        cadastrarDadosPadrao();

        int op;
        do {
            System.out.println("\n1 - Mostrar Alunos");
            System.out.println("2 - Mostrar Cursos");
            System.out.println("3 - Mostrar Especializações");
            System.out.println("4 - Mostrar Mestrados");
            System.out.println("5 - Buscar Curso por Nome");
            System.out.println("0 - Sair");
            op = sc.nextInt();

            switch (op) {
                case 0 -> System.out.println("Programa finalizado! ");
                case 1 -> listarAlunos();
                case 2 -> listarCursos();
                case 3 -> listarEspecializacoes();
                case 4 -> listarMestrados();
                case 5 -> buscarCursoPorNome();
            }
        } while (op != 0);
    }

    // a) Cadastro de objetos

    public static void cadastrarDadosPadrao() {

        alunos.add(new Ex1Aluno(1, 20, "Matheus", "12345678901", "Rua A", true,
                new Ex1Notas(7, 8, 9)));

        alunos.add(new Ex1Aluno(2, 22, "Maria", "10987654321", "Rua B", false,
                new Ex1Notas(5, 6, 4)));

        cursos.add(new Ex1Curso(1, 100, 10, "Java Básico", "Marcos", 500,
                alunos));

        especializacoes.add(new Ex1CursoEspecializacao(2, 200, 20,
                "Banco de Dados", "Maria", 1200, alunos, true));

        mestrados.add(new Ex1CursoMestrado(3, 400, 30,
                "Engenharia de Software", "José", 3000, alunos, true));
    }

    // b) Listagens

    public static void listarAlunos() {
        for (Ex1Aluno a : alunos)
            System.out.println(a + "\n");
    }

    public static void listarCursos() {
        for (Ex1Curso c : cursos)
            System.out.println(c + "\n");
    }

    public static void listarEspecializacoes() {
        for (Ex1CursoEspecializacao c : especializacoes)
            System.out.println(c + "\n");
    }

    public static void listarMestrados() {
        for (Ex1CursoMestrado c : mestrados)
            System.out.println(c + "\n");
    }

    // c) Busca por nome

    public static void buscarCursoPorNome() {
        System.out.print("Digite o nome do curso: ");
        sc.nextLine();
        String nome = sc.nextLine();

        for (Ex1Curso c : cursos)
            if (c.getNome().equalsIgnoreCase(nome))
                System.out.println("Curso Comum encontrado!");

        for (Ex1CursoEspecializacao c : especializacoes)
            if (c.getNome().equalsIgnoreCase(nome))
                System.out.println("Curso de Especialização encontrado!");

        for (Ex1CursoMestrado c : mestrados)
            if (c.getNome().equalsIgnoreCase(nome))
                System.out.println("Curso de Mestrado encontrado!");
    }
}