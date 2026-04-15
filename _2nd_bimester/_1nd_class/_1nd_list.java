package _1nd_class;

import java.util.Scanner;

public class _1nd_list {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String userInput;

        System.out.println("\n2º Bimestre - Lista de Exercícios 1");

        do {
            System.out.print("\nOptions:\n1. Com relação aos conceitos da programação orientada a objetos qual é a finalidade da classe?\n2. Como posso representar uma classe na linguagem de programação Java?\n3. Qual a diferença entre uma classe e um objeto na programação orientada a objetos?\n4. Qual a finalidade do método construtor? Qual é a assinatura do método construtor na linguagem de programação Java?\n5. Qual a utilidade dos métodos na programação orientada a objetos? O que é a assinatura de um método? Qual é a assinatura dos métodos na linguagem de programação Java?\n6. Qual é a importância do encapsulamento na programação orientada a objetos? Como podemos representar o encapsulamento na linguagem de programação Java?\n7. Qual é a importância da técnica de 'sobrecarregar' os métodos na programação orientada a objetos?\n8. Quais são os padrões de nomenclatura Java que devem ser utilizados para a definição de atributos, métodos, métodos estáticos e classes?\n9. Escreva o código fonte da classe Relógio, incluir 3 atributos, 3 métodos construtores, métodos de acesso get/set;\n10. Escreva o código fonte da classe Caneta incluir 3 atributos, 3 métodos construtores, métodos de acesso get/set;\n11. Escreva o código fonte da classe Tenis incluir 3 atributos, 3 métodos construtores, métodos de acesso get/set;\n\nE: Exit\n\nInput -> ");
            userInput = sc.nextLine();

            switch (userInput) {
            case "1":
                System.out.println("\nAnswer: A finalidade da classe é fazer uma abstração de algo da vida real, adicionando somente seus atributos essenciais para melhor organização e eficiência de código.");
                break;

            case "2":
                System.out.println("\nAnswer: Seguimos a estrutura: '[visibilidade_classe] class [Nome_classe]'.\nA visibilidade da classe pode ser feita de três maneiras: public (pode ser acessada por outras classes), private (não pode ser acessada por outras classes) e protected (não pode ser acessada por classes externas, porém classes filhas podem).\nO class é uma palavra-chave da linguagem de programação Java para a inicialização de uma classe.\nE por fim, o Nome da classe, começando com letra maiúscula é para, além de melhorar muito a organização, tornando viável para o gerenciamento do código por uma equipe, isto é, várias pessoas, das quais equipe-1 sabem exatamente o que tal classe faz, também é utilizada para chamar ");
                break;

            case "3":
                System.out.println("\nAnswer: A classe é um escopo que engloba atributos e métodos, dentre os quais, o objeto é uma estruturação que armazena informações de uma forma específica, criado pelo método especial construtor.");
                break;

            case "4":
                System.out.println("\nAnswer: A finalidade do método construtor é simples: criar um objeto a partir de atributos, isto é, argumentos, fornecidos à uma classe que possua o método construtor. Vale lembrar que é possível criar um objeto com o constructor mesmo sem os argumentos, definindo assim um constructor 'default'.");
                break;

            case "5":
                System.out.println("\nOs métodos em Programação Orientada a Objetos é utilizada para organização de código, além de otimizá-los, por fornecer uma economia gigante de código caso sejam usados mais de uma vez. A assinatura de um método é o [Nome_classe](atributos), sendo o 'identificador' daquele método, ou seja, não é possível que hajam dois métodos com lógicas diferentes que tenham a mesma assinatura.");
                break;

            case "6":
                System.out.println("\nO encapsulamento em Programação Orientada a Objetos possui sua importância no que diz respeito à proteger os dados que estão na classe em questão, se tornando necessário o uso de getters e setters para a manipulação dos mesmos. No dia a dia, isso dificulta o roubo do programa por pessoas má intencionadas.");
                break;

            case "7":
                System.out.println("\n");
                break;

            case "8":
                System.out.println("\n");
                break;

            case "9":
                System.out.println("\nCode:");
                // Ex9.runEx();

            case "10":
                System.out.println("\nCode:");
                // Ex10.runEx();
                break;

            case "11":
                System.out.println("\nCode:");
                // Ex11.runEx();
                break;

            case "e":
                System.out.println("\nEncerrando o programa...");
                System.out.println("\nPrograma Encerrado!");
                break;

            case "E":
                System.out.println("\nEncerrando Programa");
                System.out.println("\nPrograma encerrado!");
                break;
        
            default:
                System.out.println("\nQuestão não existente na lista!");
            }

        } while (!userInput.equalsIgnoreCase("E"));

        sc.close();
    }
}