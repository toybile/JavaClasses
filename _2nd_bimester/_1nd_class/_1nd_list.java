package _1nd_class;

import java.util.Scanner;

public class _1nd_list {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("2º Bimestre - Lista de Exercícios 1\n\nQual questão desejas ver? (1-11)\n-> ");
        String userInput = sc.nextLine();

        switch (userInput) {
            case "1":
                System.out.println("\nQuestion: Com relação aos conceitos da programação orientada a objetos qual é a finalidade da classe?");
                System.out.println("\nAnswer: A finalidade da classe é fazer uma abstração de algo da vida real, adicionando somente seus atributos essenciais para melhor organização e eficiência de código.");
                break;

            case "2":
                System.out.println("\nQuestion: Como posso representar uma classe na linguagem de programação Java?");
                System.out.println("\nAnswer: Seguimos a estrutura: '[visibilidade_classe] class [Nome_classe]'.\nA visibilidade da classe pode ser feita de três maneiras: public (pode ser acessada por outras classes), private (não pode ser acessada por outras classes) e protected (não pode ser acessada por classes externas, porém classes filhas podem).\nO class é uma palavra-chave da linguagem de programação Java para a inicialização de uma classe.\nE por fim, o Nome da classe, começando com letra maiúscula é para, além de melhorar muito a organização, tornando viável para o gerenciamento do código por uma equipe, isto é, várias pessoas, das quais equipe-1 sabem exatamente o que tal classe faz, também é utilizada para chamar ");
                break;

            case "3":
                System.out.println("\nQuestion: Qual a diferença entre uma classe e um objeto na programação orientada a objetos?");
                System.out.println("\nAnswer: A classe é um escopo que engloba atributos e métodos, dentre os quais, o objeto é uma estruturação que armazena informações de uma forma específica, criado pelo método especial construtor.");
                break;

            case "4":
                System.out.println("\nQuestion: Qual a finalidade do método construtor? Qual é a assinatura do método construtor na linguagem de programação Java?");
                break;

            case "5":
                System.out.println("\nQuestion: Qual a utilidade dos métodos na programação orientada a objetos? O que é a assinatura de um método? Qual é a assinatura dos métodos na linguagem de programação Java?");
                System.out.println("\nAnswer: ");
                break;

            case "6":
                System.out.println("\nQuestion: Qual é a importância do encapsulamento na programação orientada a objetos? Como podemos representar o encapsulamento na linguagem de programação Java?");
                System.out.println("\nAnswer: ");
                break;

            case "7":
                System.out.println("\nQuestion: Qual é a importância da técnica de 'sobrecarregar' os métodos na programação orientada a objetos?");
                System.out.println("\nAnswer: ");
                break;

            case "8":
                System.out.println("\nQuestion: Quais são os padrões de nomenclatura Java que devem ser utilizados para a definição de atributos, métodos, métodos estáticos e classes?");
                System.out.println("\nAnswer: ");
                break;

            case "9":
                System.out.println("Escreva o código fonte da classe Relógio, incluir 3 atributos, 3 métodos construtores, métodos de acesso get/set;");
                System.out.println("\nCode:");
                // Ex9.runEx();

            case "10":
                System.out.println("Escreva o código fonte da classe Caneta incluir 3 atributos, 3 métodos construtores, métodos de acesso get/set;");
                System.out.println("\nCode:");
                // Ex10.runEx();

            case "11":
                System.out.println("Escreva o código fonte da classe Tenis incluir 3 atributos, 3 métodos construtores, métodos de acesso get/set;");
                System.out.println("\nCode:");
                // Ex11.runEx();
        
            default:
                System.out.println("Questão não existente na lista!");
        }
    }
}