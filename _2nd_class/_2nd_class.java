package _2nd_class;

import _2nd_class.Codes;
import java.util.Scanner;

public class _2nd_class {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        String userInput;

        System.out.println("2º Bimestre - Lista de Exercícios 2");

        do {
            System.out.println("Qual questão desejas ver?");
            userInput = sc.nextLine();

            switch (userInput) {
                case "1":
                    System.out.println("\nA finalidade da classe é criar objetos que possuam métodos próprios, facilitando assim, além da organização geral do código, o próprio desenvolvimento lógico. Utilizando métodos construtores para a definição do escopo do objeto, e os métodos como funções para aquela classe.");
                    break;

                case "2":
                    System.out.println("\nA classe é o escopo geral de um objeto, enquanto este já possui seus valores (com o método construtor) e pode utilizar os métodos de sua classe.");
                    break;

                case "3":
                    System.out.println("\nO método construtor atribui os valores que o objeto iniciado em determinada classe possuirá.\nA assinatura desse método é [visibilidade - public, static, ou protected] [nomeDaClasse] ([atributos, seguindo: [tipo da variável do atributo] [nomeDaVariavelDoAtributo]])");
                    break;

                case "4":
                    System.out.println("\nOs métodos facilitam a organização e otimizam o código ao proverem determinada função, requerimento, ou não, atributos, e executando uma tarefa em específica.\nA assinatura dos métodos se dá por: [qualificador de acesso (ex: Private, Public, Protected)] [tipo de retorno (ex: String, Integer, Double, Boolean e etc] [nomeDoMetodo] ([argumentos (ex: Integer valorInteiro, String nome e etc)]). As assinaturas são o molde de como são declarados os métodos.");
                    break;
                
                case "5":
                    System.out.println("\nO encapsulamento em OOP torna o código mais seguro e melhora sua organização. Dados podem ser encapsulados como private, tornando-os inacessíveis para usuários externos, sendo muito útil para a proteção de dados pessoais, além da criptografia, é claro.\nEm Java, isso é feito com os modificadores de acesso (public, private e protected), colocando-os antes da definição de um atributo ou mesmo de méotodos.");
                    break;
                
                case "6":
                    System.out.println("\nPor motivos desconhecidos não há a questão número 6 nessa lista.");
                    break;

                case "7":
                   System.out.println("\n'sobrecarregar' os métodos em OOP é um dos conceitos do Polimorfismo, este que consiste em criar muitas variações de um mesmo método. Essa prática auxilia na criação de objetos de uma classe, visto que pode criar diversos métodos construtores que requerem diferentes atributos, mas além disso, pode também ser utilizado para aplicar diferentes lógicas para X coisas que, embora estejam num mesmo escopo, por Y razões precisam de lógicas diferentes no código em questão, sendo assim, pode haver um método que, aparentemente, faz a mesma coisa, em diferentes classes, mas em cada uma delas a lógica é aplicada de uma forma diferente. Deixando isso mais palpável, ou melhor, mais concreto, objetivo e menos abstrato, imaginemos a Cacau Show com o seu Cacau Lover: aqui há dois grupos de pessoas. Um deles paga um pouco mais caro que o outro no mesmo produto, portanto, o cálculo do valor total gasto de um grupo, mesmo que compre as mesmas coisas que alguém do outro grupo, será diferente, ou melhor, os valores serão diferentes, o cálculo, nesse exemplo em questão, não haverá diferenças, mas supondo que um desses grupos a lógica fosse Produto1 * Produto2 * ... isso claramente é uma lógica diferente, aplicada numa mesma circunstância, apenas o grupo que mudou, portanto, haverá uma 'sobrecargar' de métodos no código.");
                   break;
            }
        } while (!userInput.equalsIgnoreCase("E"));


        Codes run = new Codes();
        run.ex8();

        sc.close();
    }
}