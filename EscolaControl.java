import java.util.Scanner;

// Classe: modelo que define atributos e métodos.
// Objeto: instância criada a partir de uma classe.

// extends permite que uma classe herde atributos e métodos de outra.

// super é utilizado para acessar construtores ou membros da classe pai.

// A herança evita repetição de código e permite reaproveitamento.

// Métodos get e set permitem acessar e alterar atributos de forma controlada.

class Pessoa {
    String nome;
    int idade;

    Pessoa() {
        this.nome = "";
        this.idade = 0;
    }

    Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void exibirDados() {
        System.out.println(nome + " - " + idade + " anos");
    }
}

class Aluno extends Pessoa {
    String matricula;
    double nota;

    Aluno() {
        super();
        this.matricula = "";
        this.nota = 0;
    }

    Aluno(String nome, int idade, String matricula, double nota) {
        super(nome, idade);
        this.matricula = matricula;
        this.nota = nota;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getNota() {
        return nota;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void verificarAprovacao() {
        if (nota >= 6) {
            System.out.println("Aluno aprovado!");
        } else {
            System.out.println("Aluno reprovado!");
        }
    }

    public void alterarNota(double novaNota) {
        if (novaNota >= 0 && novaNota <= 10) {
            nota = novaNota;
            System.out.println("Nota alterada com sucesso!");
        } else {
            System.out.println("Nota inválida!");
        }
    }

    @Override
    public void exibirDados() {
        System.out.println(
            "Nome: " + nome +
            " | Idade: " + idade +
            " | Matrícula: " + matricula +
            " | Nota: " + nota
        );
    }
}

class Professor extends Pessoa {
    String disciplina;
    double salario;

    Professor() {
        super();
        this.disciplina = "";
        this.salario = 0;
    }

    Professor(String nome, int idade, String disciplina, double salario) {
        super(nome, idade);
        this.disciplina = disciplina;
        this.salario = salario;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public double getSalario() {
        return salario;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double calcularSalarioAnual() {
        return salario * 13;
    }

    public void aumentarSalario(double aumento) {
        salario += aumento;
        System.out.println("Salário atualizado!");
    }

    @Override
    public void exibirDados() {
        System.out.println(
            "Nome: " + nome +
            " | Idade: " + idade +
            " | Disciplina: " + disciplina +
            " | Salário: R$" + salario
        );
    }
}

public class EscolaControl {

    int totalAlunos = 0;
    int totalProfessores = 0;

    public boolean disponibilidadeArrayAlunos(Aluno[] alunos) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] == null) {
                return true;
            }
        }
        return false;
    }

    public boolean disponibilidadeArrayProfessores(Professor[] professores) {
        for (int i = 0; i < professores.length; i++) {
            if (professores[i] == null) {
                return true;
            }
        }
        return false;
    }

    public void cadastrarAluno(Scanner sc, Aluno[] alunos) {

        if (!disponibilidadeArrayAlunos(alunos)) {
            System.out.println("Vetor de alunos cheio!");
            return;
        }

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        int idade;

        do {
            System.out.print("Idade: ");
            idade = sc.nextInt();

            if (idade < 0) {
                System.out.println("Idade inválida!");
            }

        } while (idade < 0);

        sc.nextLine();

        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();

        double nota;

        do {
            System.out.print("Nota: ");
            nota = sc.nextDouble();

            if (nota < 0 || nota > 10) {
                System.out.println("A nota deve estar entre 0 e 10.");
            }

        } while (nota < 0 || nota > 10);

        sc.nextLine();

        Aluno novoAluno = new Aluno(nome, idade, matricula, nota);

        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] == null) {
                alunos[i] = novoAluno;
                totalAlunos++;
                break;
            }
        }

        System.out.println("Aluno cadastrado com sucesso!");
    }

    public void cadastrarProfessor(Scanner sc, Professor[] professores) {

        if (!disponibilidadeArrayProfessores(professores)) {
            System.out.println("Vetor de professores cheio!");
            return;
        }

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        int idade;

        do {
            System.out.print("Idade: ");
            idade = sc.nextInt();

            if (idade < 0) {
                System.out.println("Idade inválida!");
            }

        } while (idade < 0);

        sc.nextLine();

        System.out.print("Disciplina: ");
        String disciplina = sc.nextLine();

        System.out.print("Salário: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        Professor novoProfessor = new Professor(nome, idade, disciplina, salario);

        for (int i = 0; i < professores.length; i++) {
            if (professores[i] == null) {
                professores[i] = novoProfessor;
                totalProfessores++;
                break;
            }
        }

        System.out.println("Professor cadastrado com sucesso!");
    }

    public void listarAlunos(Aluno[] alunos) {

        if (totalAlunos == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null) {
                alunos[i].exibirDados();
                alunos[i].verificarAprovacao();
            }
        }
    }

    public void listarProfessores(Professor[] professores) {

        if (totalProfessores == 0) {
            System.out.println("Nenhum professor cadastrado.");
            return;
        }

        for (int i = 0; i < professores.length; i++) {
            if (professores[i] != null) {
                professores[i].exibirDados();
                System.out.println("Salário anual: R$" +
                    professores[i].calcularSalarioAnual());
            }
        }
    }

    public void buscarAlunoPorNome(Scanner sc, Aluno[] alunos) {

        System.out.print("Nome do aluno: ");
        String nomeBusca = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null &&
                alunos[i].getNome().equalsIgnoreCase(nomeBusca)) {

                alunos[i].exibirDados();
                alunos[i].verificarAprovacao();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Aluno não encontrado.");
        }
    }

    public void buscarProfessorPorNome(Scanner sc, Professor[] professores) {

        System.out.print("Nome do professor: ");
        String nomeBusca = sc.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < professores.length; i++) {
            if (professores[i] != null &&
                professores[i].getNome().equalsIgnoreCase(nomeBusca)) {

                professores[i].exibirDados();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Professor não encontrado.");
        }
    }

    public void exibirDadosCompletos(
        Aluno[] alunos,
        Professor[] professores
    ) {

        System.out.println("\n=== ALUNOS ===");

        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null) {
                alunos[i].exibirDados();
            }
        }

        System.out.println("\n=== PROFESSORES ===");

        for (int i = 0; i < professores.length; i++) {
            if (professores[i] != null) {
                professores[i].exibirDados();
            }
        }

        System.out.println(
            "\nTotal de alunos: " + totalAlunos
        );

        System.out.println(
            "Total de professores: " + totalProfessores
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EscolaControl escola = new EscolaControl();

        Aluno[] alunos = new Aluno[5];
        Professor[] professores = new Professor[5];

        String opcao;

        do {

            System.out.println("\n===== ESCOLA CONTROL =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Cadastrar professor");
            System.out.println("3 - Listar alunos");
            System.out.println("4 - Listar professores");
            System.out.println("5 - Buscar aluno por nome");
            System.out.println("6 - Buscar professor por nome");
            System.out.println("7 - Exibir dados completos");
            System.out.println("8 - Sair");
            System.out.print("Opção: ");

            opcao = sc.nextLine();

            switch (opcao) {

                case "1":
                    escola.cadastrarAluno(sc, alunos);
                    break;

                case "2":
                    escola.cadastrarProfessor(sc, professores);
                    break;

                case "3":
                    escola.listarAlunos(alunos);
                    break;

                case "4":
                    escola.listarProfessores(professores);
                    break;

                case "5":
                    escola.buscarAlunoPorNome(sc, alunos);
                    break;

                case "6":
                    escola.buscarProfessorPorNome(sc, professores);
                    break;

                case "7":
                    escola.exibirDadosCompletos(
                        alunos,
                        professores
                    );
                    break;

                case "8":
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (!opcao.equals("8"));

        sc.close();
    }
}