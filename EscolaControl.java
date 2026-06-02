import java.util.Scanner;

class Pessoa {
    String nome;
    int idade;

    // Construtor vazio
    Pessoa () {
        this.nome = "";
        this.idade = 0;
    }

    // Construtor com nome e idade
    Pessoa (String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Métodos get e set //
    public String getNome () {
        return nome;
    }

    public int getIdade () {
        return idade;
    }

    public void setNome (String nome) {
        this.nome = nome;
    }

    public void setIdade (int idade) {
        this.idade = idade;
    }
    // Métodos get e set//

    // Método exibirDados()
    public void exibirDados () {
        System.out.println(nome + " - " + idade + " anos");
    }
}

class Aluno extends Pessoa {
    String disciplina;
    double salario;

    // Construtor vazio
    Aluno () {
        this.disciplina = "";
        this.salario = 0;
    }

    // Construtor com nome, idade, matrícula e salario
    Aluno (String nome, int idade, String disciplina, double salario) {
        this.nome = super.nome;
        this.idade = super.idade;

        this.disciplina = disciplina;
        this.salario = salario;
    }

    // Métodos get e set //
    public String getdisciplina () {
        return disciplina;
    }

    public double getsalario () {
        return salario;
    }

    public void setdisciplina (String disciplina) {
        this.disciplina = disciplina;
    }

    public void setsalario (double salario) {
        this.salario = salario;
    }
    // Métodos get e set//

    // Método verificarAprovacao()
    public void verificarAprovacao() {
        if (salario < 6) {
            System.out.println("Aluno reprovado!");
        } else {
            System.out.println("Aluno aprovado!");
        }
    }
}

class Professor extends Pessoa {
    String disciplina;
    double salario;

    // Construtor vazio
    Professor () {
        this.disciplina = "";
        this.salario = 0;
    }

    // Construtor com nome, idade, disciplina e salário
    Professor (String nome, int idade, String disciplina, double salario) {
        this.nome = super.nome;
        this.idade = super.idade;

        this.disciplina = disciplina;
        this.salario = salario;
    }

    // Métodos get e set //
    public String getDisciplina () {
        return disciplina;
    }

    public double getSalario () {
        return salario;
    }

    public void setDisciplina (String disciplina) {
        this.disciplina = disciplina;
    }

    public void setSalario (double salario) {
        this.salario = salario;
    }
    // Métodos get e set//

    // Método calcular salário anual
    public double calcularSalarioAnual () {
        return salario * 13;
    }
}

public class EscolaControl {

    public void cadastrarAluno (String nome, int idade, String matricula, double nota) {
        // verificarPosicaoArrayAlunos();
        
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        Aluno[] alunos = new Aluno[5];
        Professor[] professores = new Professor[5];

        int totalAlunos = 0;
        int totalProfessores = 0;

        String userInput;
        do {
            System.out.print("1 - Cadastrar aluno\n2 - Cadastrar professor\n3 - Listar alunos\n4 - Listar professores\n5 - Buscar aluno por nome\n6 - Buscar professor por nome\n7 - Exibir dados completos\n8 - Sair\n-> ");
            userInput = sc.nextLine();


        } while (userInput != "8");

        sc.close();
    }
}