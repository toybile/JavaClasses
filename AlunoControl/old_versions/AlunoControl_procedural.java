import java.util.Scanner;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class AlunoControl_procedural {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String userOption;

        String[] nomes = new String[5];
        Integer[] idades = new Integer[5]; 

        System.out.println("Bem vindo ao AlunoControl!\nSistema de Cadastro de Alunos");

        do {
            int i = 0;

            System.out.print("\n1 - Cadastrar aluno\n2 - Listar alunos\n3 - Buscar aluno por nome\n4 - Calcular média de idade\n5 - Exibir data/hora atual\n6 - Sair\nOpção: ");
            userOption = sc.nextLine();

            switch (userOption) {
                case "1": // Cadastrar aluno

                    System.out.print("\nNome do(a) aluno(a): ");
                    String nome = sc.nextLine();
                    int idade;

                    do {
                        System.out.print("Idade do(a) aluno(a): ");
                        idade = Integer.parseInt(sc.nextLine());

                        if (idade < 0) {
                            System.out.println("Idade não pode ser negativa!");
                        }
                    } while (idade < 0);

                    boolean verificarVetorCheio = true;

                    for (i = 0; i < nomes.length; i++) {
                        if (nomes[i] == null) {
                            nomes[i] = nome;
                            idades[i] = idade;
                            verificarVetorCheio = false;
                            break;
                        }
                    }

                    if (verificarVetorCheio) {
                        System.out.println("O número máximo de cadastro de alunos é 5!\nInfelizmente o limite já foi excedido.");
                    }
                    break;

                case "2": // Listar alunos
                    int quantidadeAlunos = 0;

                    for (String n : nomes) {
                        if (n != null) {
                            quantidadeAlunos++;
                        }
                    }

                    System.out.println("\n" + quantidadeAlunos + " alunos cadastrados\n");

                    for (i = 0; i < nomes.length; i++) {
                        if (nomes[i] != null) {
                            System.out.print((i + 1) + ". " + nomes[i]);

                            if (idades[i] != null) {
                                System.out.println(" - " + idades[i] + " anos");
                            }
                        }
                    }

                    if (quantidadeAlunos == 0) {
                        System.out.println("Nenhum aluno foi cadastrado!");
                    }
                    break;

                case "3": // Buscar aluno por nome
                    System.out.print("\nInsira o nome do aluno: ");
                    String nomeAluno = sc.nextLine();

                    boolean comunicador = false;

                    for (i = 0; i < nomes.length; i++) {
                        if (nomes[i] != null && nomeAluno.equals(nomes[i])) {
                            comunicador = true;
                            System.out.println((i + 1) + ". " + nomes[i] + " - " + idades[i] + " anos");
                        }
                    }

                    if (!comunicador) {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;

                case "4": // Calcular média de idade
                    int contador = 0;
                    int total = 0;

                    for (i = 0; i < idades.length; i++) {
                        if (idades[i] != null) {
                            contador++;
                            total += idades[i];
                        }
                    }

                    if (contador == 0) {
                        System.out.println("Nenhum aluno cadastrado!");
                    } else {
                        int media = total / contador;
                        System.out.println("\nMédia das idades dos alunos: " + media);
                    }
                    break;

                case "5": // Exibir data/hora atual
                    System.out.println("\nPadrão: " + LocalDateTime.now());
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                    System.out.println("Formatado: " + LocalDateTime.now().format(formato));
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