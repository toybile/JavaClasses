import java.util.Scanner;
import java.time.*;
import java.time.format.DateTimeFormatter;

class Aluno {
    String nome;
    Integer idade;
    
    Aluno (String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
    }
    
    void exibir() {
        System.out.println(nome + " - " + idade + " anos");
    }
}

class Turma {
    Aluno[] alunos = new Aluno[5];
    
    Aluno requisicaoInfosAluno(Scanner sc) {
        System.out.print("\n* Nome do(a) aluno(a): ");
        String nomeAluno = sc.nextLine();
        Integer idadeAluno;
        
        // verificação idade > 0
        do {
            System.out.print("* Idade do(a) aluno(a): ");
            idadeAluno = Integer.parseInt(sc.nextLine());
            if (idadeAluno <= 0) {
                System.out.println("Não é permitida a entrada de idades negativas!");
            }
            
        } while (idadeAluno <= 0);
        
        return new Aluno(nomeAluno, idadeAluno);
    }

    void cadastrar(Aluno aluno) {
        boolean verificador = true;
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] == null) {
                alunos[i] = aluno;
                verificador = false;
                break;
            }
        }
        if (verificador) { // verificando se Aluno[] alunos está cheio
            System.out.println("Infelizmente o número máximo de alunos foi atingido...\nCadastro não realizado!");
        } else {
            System.out.println("Cadastro efetuado com sucesso!");
        }
    }

    void listar() {
        int quantidadeAlunos = quantidadeAlunos();
        System.out.println("\nA turma possui " + quantidadeAlunos + " alunos\n");
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null) {
                System.out.print((i + 1) + ". ");
                alunos[i].exibir();
            }
        }
    }
    
    void buscarAluno(Scanner sc) {
        System.out.print("\n* Nome do(a) aluno(a): ");
        String nomeAluno = sc.nextLine();
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null && nomeAluno.equals(alunos[i].nome)) {
                System.out.print("\n" + (i + 1) + ". ");
                alunos[i].exibir();
            }
        }
    }

    void mediaIdade() {
        int denominador = 0;
        int numerador = 0;
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null) {
                denominador++;
                numerador += alunos[i].idade;
            }
        }
        System.out.println("\n" + numerador / denominador + " anos");
    }

    // Métodos requisitados somente por outros métodos //
    int quantidadeAlunos() {
        int quantidadeAlunos = 0;
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null) {
                quantidadeAlunos++;
            }
        }
        return quantidadeAlunos;
    }
    // Métodos requisitados somente por outros métodos //
}

public class AlunoControl_OOP {

    public static String menu(Scanner sc) {
        System.out.print("\n    // Menu //\n1 - Cadastrar aluno\n2 - Listar alunos\n3 - Buscar aluno por nome\n4 - Calcular média de idade\n5 - Exibir data/hora atual\n6 - Sair\n    -> ");
        String userOption = sc.nextLine();
        return userOption;
    }
    
    public static void exibirDataHora() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("\nHorário de Brasília: " + LocalDateTime.now().format(formato));
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Turma turma = new Turma();
        String userOption;
        System.out.println("Bem vindo(a) ao AlunoControl!\nSistema de Cadastro de Alunos");

        do { userOption = menu(sc);
            
            switch (userOption) {
                case "1": // Cadastrar
                    Aluno aluno = turma.requisicaoInfosAluno(sc);
                    turma.cadastrar(aluno);
                    break;

                case "2": // Listar
                    turma.listar();
                    break;

                case "3": // Buscar aluno por nome
                    turma.buscarAluno(sc);
                    break;
                    
                case "4": // Calcular média de idade
                    turma.mediaIdade();
                    break;
                    
                case "5": // Exibir data/hora atual
                    exibirDataHora();
                    break;
                    
                case "6": // Sair
                    System.out.println("\nSaindo do sistema...");
                    break;
                    
                default:
                    System.out.println("\nOpção inválida");
            }
        } while (!userOption.equals("6"));

        sc.close();
    }
}